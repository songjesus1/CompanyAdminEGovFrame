package com.example.companyadmin.domain.asset.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "admin_user_asset",
        comment = "사원별 보유 자산",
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

        @Column(name = "admin_user_id", comment="관리자 유저 id")
        private Long adminUserId;

        @Column(name = "proposal_approval_id", comment="최초 지급 시 승인 id")
        private Long proposalApprovalId;

        @Column(name = "asset_id", comment="자산 id")
        private Long assetId;

        public AdminUserAsset(Long adminUserId, Long proposalApprovalId, Long assetId) {
                this.adminUserId = adminUserId;
                this.proposalApprovalId = proposalApprovalId;
                this.assetId = assetId;
        }
}
