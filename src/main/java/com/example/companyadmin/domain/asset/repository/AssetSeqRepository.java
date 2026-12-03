package com.example.companyadmin.domain.asset.repository;

import com.example.companyadmin.domain.asset.entity.AssetSeq;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AssetSeqRepository extends JpaRepository<AssetSeq, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM AssetSeq s WHERE s.seqKey = :seqKey")
    Optional<AssetSeq> findByIdForUpdate(@Param("seqKey") String seqKey);
}
