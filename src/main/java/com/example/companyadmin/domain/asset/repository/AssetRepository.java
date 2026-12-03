package com.example.companyadmin.domain.asset.repository;

import com.example.companyadmin.domain.asset.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    Asset findByIdEquals(Long id);
}
