package com.example.companyadmin.domain.asset.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

@Entity
@Comment("사원별 보유 자산")
@Table(
        name = "admin_user_asset",
        indexes = {
                @Index(name = "idx_admin_user_asset_admin_user_id", columnList = "admin_user_id"),
                @Index(name = "idx_proposal_approval_id", columnList = "proposal_approval_id"),
                @Index(name = "idx_admin_user_asset_asset_id", columnList = "asset_id"),
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AdminUserAsset {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Comment("관리자 유저 id")
        @Column(name = "admin_user_id")
        private Long adminUserId;

        @Comment("최초 지급 시 승인 id")
        @Column(name = "proposal_approval_id")
        private Long proposalApprovalId;

        @Comment("자산 id")
        @Column(name = "asset_id")
        private Long assetId;

        public AdminUserAsset(Long adminUserId, Long proposalApprovalId, Long assetId) {
                this.adminUserId = adminUserId;
                this.proposalApprovalId = proposalApprovalId;
                this.assetId = assetId;
        }
}
