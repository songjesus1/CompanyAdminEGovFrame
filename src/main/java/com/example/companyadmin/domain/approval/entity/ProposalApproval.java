package com.example.companyadmin.domain.approval.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(
        name = "proposal_approval",
        comment = "기안문 승인여부",
        indexes = {
                @Index(name = "idx_proposal_id", columnList = "proposal_id"),
                @Index(name = "idx_approval_status_code_id", columnList = "approval_status_code_id"),
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProposalApproval extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "proposal_id", comment="기안 id")
    private Long proposalId;

    @Column(name = "approval_status_code_id", comment="승인 상태 상세코드 id")
    private Long approvalStatusCodeId;

    public ProposalApproval(Long proposalId, Long approvalStatusCodeId) {
        this.proposalId = proposalId;
        this.approvalStatusCodeId = approvalStatusCodeId;
    }
}
