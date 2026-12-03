package com.example.companyadmin.domain.approval.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(
        name = "proposal",
        comment = "기안",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_proposal_doc_number", columnNames = "doc_number")
        },
        indexes = {
                @Index(name = "idx_doc_type_code_id", columnList = "doc_type_code_id"),
                @Index(name = "idx_proposal_admin_user_id", columnList = "proposal_admin_user_id"),
                @Index(name = "idx_proposal_asset_id", columnList = "asset_id"),
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Proposal extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "doc_number", comment="문서번호('AST-{연도}-{일련번호 5자리}'로 자동 채번)", nullable = false, length = 20)
    private String docNumber;

    @Column(name = "doc_type_code_id", comment="문서 종류 상세코드 id")
    private Long docTypeCodeId;

    @Column(name = "proposal_admin_user_id", comment="기안자 id")
    private Long proposalAdminUserId;

    @Column(name = "title", comment="제목", nullable = false, length = 100)
    private String title;

    @Column(name = "asset_id", comment="자산 id")
    private Long assetId;

    @Column(name = "target_completion_dt", comment = "희망 처리일", nullable = false)
    private LocalDate targetCompletionDt;

    @Column(name = "reason", comment="상세 사유", columnDefinition = "TEXT", nullable = false)
    private String reason;

    @Column(name = "comment", comment="비고", columnDefinition = "TEXT", nullable = false)
    private String comment;

    public Proposal(String docNumber, Long docTypeCodeId, Long proposalAdminUserId, String title, Long assetId, LocalDate targetCompletionDt, String reason, String comment) {
        this.docNumber = docNumber;
        this.docTypeCodeId = docTypeCodeId;
        this.proposalAdminUserId = proposalAdminUserId;
        this.title = title;
        this.assetId = assetId;
        this.targetCompletionDt = targetCompletionDt;
        this.reason = reason;
        this.comment = comment;
    }
}
