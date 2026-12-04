package com.example.companyadmin.domain.approval.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

import java.time.LocalDate;

@Entity
@Comment("기안")
@Table(
        name = "proposal",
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

    @Comment("문서번호('AST-{연도}-{일련번호 5자리}'로 자동 채번)")
    @Column(name = "doc_number", nullable = false, length = 20)
    private String docNumber;

    @Comment("문서 종류 상세코드 id")
    @Column(name = "doc_type_code_id")
    private Long docTypeCodeId;

    @Comment("기안자 id")
    @Column(name = "proposal_admin_user_id")
    private Long proposalAdminUserId;

    @Comment("제목")
    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Comment("자산 id")
    @Column(name = "asset_id")
    private Long assetId;

    @Comment("희망 처리일")
    @Column(name = "target_completion_dt", nullable = false)
    private LocalDate targetCompletionDt;

    @Comment("상세 사유")
    @Column(name = "reason", columnDefinition = "TEXT", nullable = false)
    private String reason;

    @Comment("비고")
    @Column(name = "comment", columnDefinition = "TEXT", nullable = false)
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
