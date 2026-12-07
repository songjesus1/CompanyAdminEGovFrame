package com.example.companyadmin.domain.asset.service;

import com.example.companyadmin.domain.asset.dto.*;
import com.example.companyadmin.domain.asset.entity.Asset;
import com.example.companyadmin.domain.asset.repository.AssetRepository;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.domain.system.repository.CommonGroupCodeRepository;
import com.example.companyadmin.global.common.AssetNumberGenerator;
import com.example.companyadmin.global.common.CommonCodeUtils;
import com.example.companyadmin.global.common.PageResponse;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AssetManagerServiceImpl extends EgovAbstractServiceImpl implements AssetManagerService{
    private final Executor taskExecutor;

    private final AssetNumberGenerator assetNumberGenerator;

    private final AssetRepository assetRepository;
    private final AdminUserRepository adminUserRepository;
    private final CommonGroupCodeRepository commonGroupCodeRepository;
    private final CommonDetailCodeRepository commonDetailCodeRepository;

    private final List<String> createAssetRequestCodes = List.of(
            CommonCodeUtils.ASSET_TYPE_GROUP_CODE,
            CommonCodeUtils.ASSET_STATUS_GROUP_CODE,
            CommonCodeUtils.WARRANTY_PERIOD_GROUP_CODE
    );

    //자산 등록 시 자산 분류,상태,보증 기간 그룹 코드 검증 함수
    private AssetCreateValidationCodeDto createAssetRequestCodeValidate(
            Long typeCodeId,
            Long statusCodeId,
            Long warrantyPeriodCodeId
    ){
        //공통코드가 각 그룹코드 데이터에 있는지 확인한다.
        List<Long> detailCodeIds = List.of(
                typeCodeId,
                statusCodeId,
                warrantyPeriodCodeId
        );
        List<String> groupCodeIds = createAssetRequestCodes;

        // 두 테이블 조회를 병렬로 실행
        CompletableFuture<Map<Long, CommonDetailCode>> detailFuture = CompletableFuture.supplyAsync(
                () -> commonDetailCodeRepository.findAllById(detailCodeIds).stream()
                        .collect(Collectors.toMap(CommonDetailCode::getId, Function.identity())),
                taskExecutor
        );

        CompletableFuture<Map<String, CommonGroupCode>> groupFuture = CompletableFuture.supplyAsync(
                () -> commonGroupCodeRepository.findByGroupCodeIdIn(groupCodeIds).stream()
                        .collect(Collectors.toMap(CommonGroupCode::getGroupCodeId, Function.identity())),
                taskExecutor
        );

        // 두 조회가 모두 끝날 때까지 대기
        CompletableFuture.allOf(detailFuture, groupFuture).join();

        Map<Long, CommonDetailCode> detailCodeMap = detailFuture.join();
        Map<String, CommonGroupCode> groupCodeMap = groupFuture.join();

        // 검증 로직

        //자산 분류 코드
        CommonDetailCode typeCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(typeCodeId),
                groupCodeMap.get(CommonCodeUtils.ASSET_TYPE_GROUP_CODE),
                ErrorCode.NO_ASSET_TYPE_CODE_SEARCHED
        );

        //자산 상태 코드
        CommonDetailCode statusCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(statusCodeId),
                groupCodeMap.get(CommonCodeUtils.ASSET_STATUS_GROUP_CODE),
                ErrorCode.NO_ASSET_STATUS_CODE_SEARCHED
        );

        //보증 기간 코드
        CommonDetailCode warrantyPeriodCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(warrantyPeriodCodeId),
                groupCodeMap.get(CommonCodeUtils.WARRANTY_PERIOD_GROUP_CODE),
                ErrorCode.NO_ASSET_WARRANTY_PERIOD_CODE_SEARCHED
        );

        return new AssetCreateValidationCodeDto(typeCode, statusCode, warrantyPeriodCode);
    }

    @Override
    public Asset createAsset(CreateAssetRequestDto request) {
        //공통코드가 각 그룹코드 데이터에 있는지 확인한다.
        AssetCreateValidationCodeDto assetCreateValidationCodes = createAssetRequestCodeValidate(
                request.typeCodeId(), request.statusCodeId(), request.warrantyPeriodCodeId()
        );

        //managerid가 adminuser에서 사용중인지 확인한다.
        AdminUser adminUser = adminUserRepository.findByIdEquals(request.managerId());
        if(adminUser == null || !"Y".equals(adminUser.getUseYn())){
            throw new CustomException(ErrorCode.NO_ADMIN_FOUND);
        }

        //검증이 끝났을 시 생성 진행

        //자산번호 채번
        String assetNo = assetNumberGenerator.generateAssetNo();

        //String assetNumber, Long typeCodeId, String modelName, String manufacturer, String serialNumber, LocalDate introductionDt, Long price, Long statusCodeId, String storeName, Long warrantyPeriodCodeId, Long managerId, String comment
        Asset asset = new Asset(
                assetNo,
                assetCreateValidationCodes.getTypeCode().getId(),
                request.modelName(),
                request.manufacturer(),
                request.serialNumber(),
                request.introductionDt(),
                request.price(),
                assetCreateValidationCodes.getStatusCode().getId(),
                request.storeName(),
                assetCreateValidationCodes.getWarrantyPeriodCode().getId(),
                request.managerId(),
                request.comment()
        );
        return assetRepository.save(asset);
    }

    @Override
    public Asset updateAsset(UpdateAssetRequestDto request) {
        Asset asset = assetRepository.findByIdEquals(request.id());
        if(asset == null){
            throw new CustomException(ErrorCode.NO_ASSET_FOUND);
        }

        if(!request.warrantyPeriodCodeId().equals(asset.getWarrantyPeriodCodeId())){
            CommonDetailCode warrantyPeriodCode = commonDetailCodeRepository.validateGroupCode(
                    request.warrantyPeriodCodeId(),
                    CommonCodeUtils.WARRANTY_PERIOD_GROUP_CODE
            );
            if(warrantyPeriodCode == null){
                throw new CustomException(ErrorCode.NO_ASSET_WARRANTY_PERIOD_CODE_SEARCHED);
            }
        }

        asset.update(request);

        return asset;
    }

    @Override
    public void deleteAsset(Long id) {
        Asset asset = assetRepository.findByIdEquals(id);
        if(asset == null){
            throw new CustomException(ErrorCode.NO_ASSET_FOUND);
        }
        assetRepository.delete(asset);
    }

    @Override
    public PageResponse<AssetListResponseDto> getAssetList(AssetListRequestDto request, Pageable pageable) {
        //자산 분류 코드 검증
        if(!request.typeCodeId().equals(0L)){
            CommonDetailCode assetTypeCode = commonDetailCodeRepository.validateGroupCode(
                    request.typeCodeId(),
                    CommonCodeUtils.ASSET_TYPE_GROUP_CODE
            );
            if(assetTypeCode == null){
                throw new CustomException(ErrorCode.NO_ASSET_TYPE_CODE_SEARCHED);
            }
        }

        //자산 상태 코드 검증
        if(!request.statusCodeId().equals(0L)){
            CommonDetailCode assetStatusCode = commonDetailCodeRepository.validateGroupCode(
                    request.statusCodeId(),
                    CommonCodeUtils.ASSET_STATUS_GROUP_CODE
            );
            if(assetStatusCode == null){
                throw new CustomException(ErrorCode.NO_ASSET_STATUS_CODE_SEARCHED);
            }
        }

        return PageResponse.of(assetRepository.getAssetList(
                request.typeCodeId(),
                request.statusCodeId(),
                request.introductionStartDt(),
                request.introductionEndDt(),
                request.keyword(),
                request.pageAbleYn().equals("Y") ? pageable : Pageable.unpaged(pageable.getSort())
        ));
    }

    @Override
    public AssetDetailResponseDto getAssetDetail(Long id) {
        return assetRepository.getAssetDetail(id);
    }

    @Override
    public List<AssetManagerAdminSearchListResponseDto> getAssetManagerAdminList(String keyword) {
        return adminUserRepository.searchAssetManagerList(keyword);
    }

    @Override
    public void updateAssetStatus(UpdateAssetStatusRequestDto request) {
        CommonDetailCode assetStatusCode = commonDetailCodeRepository.validateGroupCode(
                request.statusCodeId(),
                CommonCodeUtils.ASSET_STATUS_GROUP_CODE
        );
        if(assetStatusCode == null || assetStatusCode.getDetailCodeId().equals(CommonCodeUtils.ASSET_STATUS_USING)){
            throw new CustomException(ErrorCode.NO_ASSET_STATUS_CODE_SEARCHED);
        }

        assetRepository.updateAssetStatusNotUsing(request.assetIds(), request.statusCodeId());
    }
}
