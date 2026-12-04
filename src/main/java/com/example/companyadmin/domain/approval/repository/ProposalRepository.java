package com.example.companyadmin.domain.approval.repository;

import com.example.companyadmin.domain.approval.entity.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProposalRepository extends JpaRepository<Proposal, Long> {
}
