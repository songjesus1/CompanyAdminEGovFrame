package com.example.companyadmin.domain.asset.repository;

import com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto;
import com.example.companyadmin.domain.asset.entity.AdminUserAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AdminUserAssetRepository extends JpaRepository<AdminUserAsset, Long> {
    AdminUserAsset findByAdminUserIdEqualsAndAssetIdEquals(Long adminUserId, Long assetId);

    @Query("SELECT new com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto(" +
            "   COUNT(aua.id), " +
            "   CAST(MAX(pa.createdAt) AS LocalDate)" +
            ") " +
            "FROM AdminUserAsset aua " +
            "JOIN Asset a ON a.id = aua.assetId " +
            "JOIN CommonDetailCode cdc ON cdc.id = a.statusCodeId " +
            "LEFT JOIN ProposalApproval pa ON pa.id = aua.proposalApprovalId " +
            "WHERE aua.adminUserId = :adminUserId " +
            "  AND cdc.detailCodeId IN ('USING', 'REPAIR')")
    RetentionAssetStatResponseDto getRetentionAssetStat(@Param("adminUserId") Long adminUserId);
}
