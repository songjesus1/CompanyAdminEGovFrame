package com.example.companyadmin.domain.approval.repository;

import com.example.companyadmin.domain.approval.entity.ProposalSeq;
import com.example.companyadmin.domain.asset.entity.AssetSeq;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProposalSeqRepository extends JpaRepository<ProposalSeq, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM ProposalSeq s WHERE s.seqKey = :seqKey")
    Optional<ProposalSeq> findByIdForUpdate(@Param("seqKey") String seqKey);
}
