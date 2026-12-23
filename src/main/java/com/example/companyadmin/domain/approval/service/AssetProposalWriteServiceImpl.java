package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.assetproposalwrite.CreateAssetProposalRequestDto;
import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetRequestDto;
import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto;
import com.example.companyadmin.domain.approval.entity.Proposal;
import com.example.companyadmin.domain.approval.repository.ProposalRepository;
import com.example.companyadmin.domain.asset.entity.Asset;
import com.example.companyadmin.domain.asset.repository.AssetRepository;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.global.common.CommonCodeUtils;
import com.example.companyadmin.global.common.FileStorageService;
import com.example.companyadmin.global.common.PageResponse;
import com.example.companyadmin.global.common.ProposalDocNumberGenerator;
import com.example.companyadmin.global.config.security.JwtTokenProvider;
import com.example.companyadmin.global.entity.AttachFile;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import com.example.companyadmin.global.repository.AttachFileRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AssetProposalWriteServiceImpl extends EgovAbstractServiceImpl implements AssetProposalWriteService{
    @Value("${file.sub-folder-base}")
    private String subFolderBase;

    private final JwtTokenProvider jwtTokenProvider;

    private final FileStorageService fileStorageService;
    private final ProposalDocNumberGenerator proposalDocNumberGenerator;

    private final AdminUserRepository adminUserRepository;
    private final AttachFileRepository attachFileRepository;
    private final CommonDetailCodeRepository commonDetailCodeRepository;
    private final AssetRepository assetRepository;
    private final ProposalRepository proposalRepository;

    @Override
    public Proposal createAssetProposal(HttpServletRequest servletRequest, CreateAssetProposalRequestDto request, List<MultipartFile> files) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(servletRequest, adminUserRepository);

        //문서 종류 코드 검증
        CommonDetailCode docTypeCode = commonDetailCodeRepository.validateGroupCode(
                request.docTypeCodeId(),
                CommonCodeUtils.PROPOSAL_DOCUMENT_TYPE
        );
        if(docTypeCode == null){
            throw new CustomException(ErrorCode.NO_PROPOSAL_DOC_TYPE_CODE_SEARCHED);
        }

        //대상 자산 검증
        Asset asset = assetRepository.findByIdEquals(request.assetId());
        if(asset == null){
            throw new CustomException(ErrorCode.NO_ASSET_FOUND);
        }
        CommonDetailCode statusCode = commonDetailCodeRepository.findByIdEquals(asset.getStatusCodeId());

        //자산 취득 신청일 경우 재고만 허용
        if(docTypeCode.getDetailCodeId().equals(CommonCodeUtils.ASSET_ACQUISITION_REQUEST_DETAIL_TYPE)){
            if(!statusCode.getDetailCodeId().equals(CommonCodeUtils.ASSET_STATUS_REMAIN)){
                throw new CustomException(ErrorCode.ASSET_STATUS_TYPE_NOT_MATCH);
            }
        }else{
            //나머지일 경우 사용중만 허용
            if(!statusCode.getDetailCodeId().equals(CommonCodeUtils.ASSET_STATUS_USING)){
                throw new CustomException(ErrorCode.ASSET_STATUS_TYPE_NOT_MATCH);
            }
        }

        //기안문 데이터 저장

        //문서번호 채번
        String proposalDocNo = proposalDocNumberGenerator.generateProposalDocNo();

        //String docNumber, Long docTypeCodeId, Long proposalAdminUserId, String title, Long assetId, LocalDate targetCompletionDt, String reason, String comment
        Proposal proposal = new Proposal(
                proposalDocNo,
                request.docTypeCodeId(),
                adminUser.getId(),
                request.title(),
                request.assetId(),
                request.targetCompletionDt(),
                request.reason(),
                request.comment()
        );
        proposal = proposalRepository.save(proposal);

        //첨부파일 저장
        if (files != null && !files.isEmpty()) {
            List<AttachFile> attachFiles = fileStorageService.storeFiles(files, subFolderBase+"/proposal", "APPROVAL", proposal.getId());
            attachFileRepository.saveAll(attachFiles);
        }

        return proposal;
    }

    @Override
    public PageResponse<ProposalWriteAssetResponseDto> searchAssetByProposalWrite(
            ProposalWriteAssetRequestDto request,
            Pageable pageable
    ) {
        //문서 종류 코드 검증
        CommonDetailCode docTypeCode = commonDetailCodeRepository.validateGroupCode(
                request.docTypeCodeId(),
                CommonCodeUtils.PROPOSAL_DOCUMENT_TYPE
        );
        if(docTypeCode == null){
            throw new CustomException(ErrorCode.NO_PROPOSAL_DOC_TYPE_CODE_SEARCHED);
        }

        return PageResponse.of(assetRepository.searchProposalWriteAsset(
                docTypeCode.getDetailCodeId(),
                request.typeCodeId(),
                request.keyword(),
                pageable
        ));
    }

    @Override
    public ProposalWriteAssetResponseDto getAssetDetailByProposalWrite(Long id) {
        return assetRepository.getAssetDetailProposalWriteAsset(id);
    }
}
