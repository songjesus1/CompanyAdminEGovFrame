package com.example.companyadmin.domain.asset.repository;

import com.example.companyadmin.domain.asset.dto.RetentionAssetListResponseDto;
import com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto;
import com.example.companyadmin.domain.asset.entity.AdminUserAsset;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AdminUserAssetRepository extends JpaRepository<AdminUserAsset, Long> {
    /** stat */
    @Query("SELECT COUNT(aua.id) " +
            "FROM AdminUserAsset aua " +
            "JOIN Asset a ON a.id = aua.assetId " +
            "JOIN CommonDetailCode cdc ON cdc.id = a.statusCodeId " +
            "WHERE aua.adminUserId = :adminUserId " +
            "  AND cdc.detailCodeId IN ('USING', 'REPAIR')"
    )
    Long getMyRetentionAssetCount(@Param("adminUserId") Long adminUserId);

    @Query("SELECT new com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto(" +
            "   COUNT(aua.id), " +
            "   CAST(MAX(pa.createdAt) AS LocalDate)" +
            ") " +
            "FROM AdminUserAsset aua " +
            "JOIN Asset a ON a.id = aua.assetId " +
            "JOIN CommonDetailCode cdc ON cdc.id = a.statusCodeId " +
            "LEFT JOIN ProposalApproval pa ON pa.id = aua.proposalApprovalId " +
            "WHERE aua.adminUserId = :adminUserId " +
            "  AND cdc.detailCodeId IN ('USING', 'REPAIR')"
    )
    RetentionAssetStatResponseDto getRetentionAssetStat(@Param("adminUserId") Long adminUserId);

    /** find */
    AdminUserAsset findByAdminUserIdEqualsAndAssetIdEquals(Long adminUserId, Long assetId);

    /** list */
    @Query("SELECT new com.example.companyadmin.domain.asset.dto.RetentionAssetListResponseDto(" +
            "   a.id, " +
            "   a.assetNumber, " +
            "   at.detailCodeName, " +
            "   a.modelName, " +
            "   CAST(pa.createdAt AS LocalDate), " +
            "   cdc.detailCodeName, " +
            "   a.comment " +
            ")" +
            "FROM AdminUserAsset aua " +
            "JOIN Asset a ON a.id = aua.assetId " +
            "JOIN CommonDetailCode cdc ON cdc.id = a.statusCodeId " +
            "JOIN CommonDetailCode at ON at.id = a.typeCodeId " +
            "LEFT JOIN ProposalApproval pa ON pa.id = aua.proposalApprovalId " +
            "WHERE aua.adminUserId = :adminUserId " +
            "  AND cdc.detailCodeId IN ('USING', 'REPAIR')"
    )
    Page<RetentionAssetListResponseDto> getRetentionAssetList(
            @Param("adminUserId") Long adminUserId,
            Pageable pageable
    );
}
