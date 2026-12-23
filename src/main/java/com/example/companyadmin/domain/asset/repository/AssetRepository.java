package com.example.companyadmin.domain.asset.repository;

import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto;
import com.example.companyadmin.domain.asset.dto.AssetDetailResponseDto;
import com.example.companyadmin.domain.asset.dto.AssetListResponseDto;
import com.example.companyadmin.domain.asset.entity.Asset;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    /** update */
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Asset a
        SET a.statusCodeId = (
            SELECT target.id
            FROM CommonDetailCode target
            WHERE target.detailCodeId = (
                CASE (SELECT doc.detailCodeId FROM CommonDetailCode doc WHERE doc.id = :docTypeCodeId)
                    WHEN 'ACQ' THEN 'USING'
                    WHEN 'RET' THEN 'DISCARD'
                    WHEN 'REP' THEN 'REPAIR'
                    ELSE NULL
                END
            )
        )
        WHERE a.id = :id
          AND EXISTS (
              SELECT 1 FROM CommonDetailCode doc
              WHERE doc.id = :docTypeCodeId
                AND doc.detailCodeId IN ('ACQ', 'RET', 'REP')
          )
    """)
    void updateAssetStaus(@Param("id")Long id, @Param("docTypeCodeId")Long docTypeCodeId);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query(
            "UPDATE Asset a " +
            "SET a.statusCodeId = :statusCodeId " +
            "WHERE a.id IN :assetIds AND " +
                    "EXISTS (" +
                    "   SELECT 1 FROM CommonDetailCode sc " +
                    "   WHERE sc.detailCodeId <> 'USING' " +
                    ")"
    )
    void updateAssetStatusNotUsing(@Param("assetIds")List<Long> assetIds, @Param("statusCodeId")Long statusCodeId);

    /** find */
    Asset findByIdEquals(Long id);

    @Query(
            "SELECT new com.example.companyadmin.domain.asset.dto.AssetDetailResponseDto(" +
                    "a.id, " +
                    "a.typeCodeId, " +
                    "a.modelName, " +
                    "a.manufacturer, " +
                    "a.serialNumber, " +
                    "a.introductionDt, " +
                    "a.price, " +
                    "a.statusCodeId, " +
                    "a.storeName, " +
                    "a.warrantyPeriodCodeId, " +
                    "au.name, " +
                    "aud.detailCodeName, " +
                    "COALESCE(CONCAT(au.name, '(', aud.detailCodeName, ')'), '-'), " +
                    "a.comment" +
                    ")" +
            "FROM Asset a " +
            "LEFT JOIN AdminUserAsset aua ON aua.id = (" +
            "    SELECT MAX(auaSub.id) " +
            "    FROM AdminUserAsset auaSub " +
            "    WHERE auaSub.assetId = a.id" +
            ") " +
            "LEFT JOIN AdminUser au ON au.id = aua.adminUserId " +
            "LEFT JOIN CommonDetailCode aud ON aud.id = au.departmentCodeId " +
            "WHERE a.id = :id"
    )
    AssetDetailResponseDto getAssetDetail(@Param("id")Long id);

    @Query(
            "SELECT new com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto(" +
                    "a.id, " +
                    "a.assetNumber, " +
                    "tc.detailCodeName, " +
                    "a.modelName, " +
                    "sc.detailCodeName " +
                    ")" +
                    "FROM Asset a " +
                    "LEFT JOIN CommonDetailCode sc ON sc.id = a.statusCodeId " +
                    "LEFT JOIN CommonDetailCode tc ON tc.id = a.typeCodeId " +
                    "WHERE a.id = :id"
    )
    ProposalWriteAssetResponseDto getAssetDetailProposalWriteAsset(@Param("id")Long id);

    /** list */
    @Query(
            "SELECT new com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto(" +
                    "a.id, " +
                    "a.assetNumber, " +
                    "tc.detailCodeName, " +
                    "a.modelName, " +
                    "sc.detailCodeName " +
                    ")" +
            "FROM Asset a " +
            "LEFT JOIN CommonDetailCode sc ON sc.id = a.statusCodeId " +
            "LEFT JOIN CommonDetailCode tc ON tc.id = a.typeCodeId " +
            "WHERE sc.detailCodeId = (CASE WHEN :docTypeCodeId = 'ACQ' THEN 'REMAIN' ELSE 'USING' END) AND " +
                    "(:typeCodeId = 0L OR a.typeCodeId = :typeCodeId) AND " +
                    "(:keyword IS NULL OR :keyword = '' " +
                    "       OR LOWER(a.modelName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
                    "       OR LOWER(a.assetNumber) LIKE LOWER(CONCAT('%', :keyword, '%')))"
    )
    Page<ProposalWriteAssetResponseDto> searchProposalWriteAsset(
            @Param("docTypeCodeId")String docTypeCodeId,
            @Param("typeCodeId")Long typeCodeId,
            @Param("keyword")String keyword,
            Pageable pageable
    );

    @Query(
            "SELECT new com.example.companyadmin.domain.asset.dto.AssetListResponseDto(" +
                    "a.id, " +
                    "a.assetNumber, " +
                    "at.detailCodeName, " +
                    "a.modelName, " +
                    "au.name, " +
                    "aud.detailCodeName, " +
                    "COALESCE(CONCAT(au.name, '(', aud.detailCodeName, ')'), '-'), " +
                    "a.introductionDt, " +
                    "ast.detailCodeName," +
                    "ast.detailCodeId " +
                    ")" +
            "FROM Asset a " +
            "LEFT JOIN CommonDetailCode at ON at.id = a.typeCodeId " +
            "LEFT JOIN CommonDetailCode ast ON ast.id = a.statusCodeId " +
            "LEFT JOIN AdminUserAsset aua ON aua.id = (" +
            "    SELECT MAX(auaSub.id) " +
            "    FROM AdminUserAsset auaSub " +
            "    WHERE auaSub.assetId = a.id" +
            ") " +
            "LEFT JOIN AdminUser au ON au.id = aua.adminUserId " +
            "LEFT JOIN CommonDetailCode aud ON aud.id = au.departmentCodeId " +
            "WHERE (:typeCodeId = 0L OR a.typeCodeId = :typeCodeId) AND " +
                    "(:statusCodeId = 0L OR a.statusCodeId = :statusCodeId) AND " +
                    "(:introductionStartDt <= a.introductionDt AND a.introductionDt <= :introductionEndDt) AND " +
                    "(:keyword IS NULL OR :keyword = '' " +
                    "       OR LOWER(COALESCE(au.name, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
                    "       OR LOWER(a.assetNumber) LIKE LOWER(CONCAT('%', :keyword, '%')))"
    )
    Page<AssetListResponseDto> getAssetList(
            @Param("typeCodeId")Long typeCodeId,
            @Param("statusCodeId")Long statusCodeId,
            @Param("introductionStartDt") LocalDate introductionStartDt,
            @Param("introductionEndDt") LocalDate introductionEndDt,
            @Param("keyword")String keyword,
            Pageable pageable
    );
}
