package com.example.companyadmin.domain.approval.repository;

import com.example.companyadmin.domain.approval.entity.ProposalApproval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProposalApprovalRepository extends JpaRepository<ProposalApproval, Long> {
}
