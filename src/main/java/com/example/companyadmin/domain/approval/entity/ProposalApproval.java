package com.example.companyadmin.domain.approval.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

import java.time.LocalDate;

@Entity
@Comment("기안문 승인여부")
@Table(
        name = "proposal_approval",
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

    @Comment("기안 id")
    @Column(name = "proposal_id")
    private Long proposalId;

    @Comment("승인 상태 상세코드 id")
    @Column(name = "approval_status_code_id")
    private Long approvalStatusCodeId;

    public ProposalApproval(Long proposalId, Long approvalStatusCodeId) {
        this.proposalId = proposalId;
        this.approvalStatusCodeId = approvalStatusCodeId;
    }
}
