package com.example.companyadmin.domain.asset.repository;

import com.example.companyadmin.domain.asset.entity.AdminUserAsset;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AdminUserAssetRepository extends JpaRepository<AdminUserAsset, Long> {
    AdminUserAsset findByAdminUserIdEqualsAndAssetIdEquals(Long adminUserId, Long assetId);
}
