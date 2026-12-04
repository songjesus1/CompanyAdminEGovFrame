package com.example.companyadmin.domain.system.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

@Entity
@Comment("관리자 유저가 가진 권한들")
@Table(
    name = "admin_user_auth",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_admin_user_auth",
            columnNames = {"admin_user_id", "admin_auth_code_id"} // 두 컬럼의 조합만 유니크하게 설정
        )
    },
    indexes = {
        @Index(name = "idx_admin_user_id", columnList = "admin_user_id"),
        @Index(name = "idx_admin_auth_code_id", columnList = "admin_auth_code_id"),
    }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class AdminUserAuth {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Comment("관리자 유저 id")
    @Column(name = "admin_user_id")
    private Long adminUserId;

    @Comment("관리자 권한 상세코드 id")
    @Column(name = "admin_auth_code_id")
    private Long adminAuthCodeId;

    public AdminUserAuth(Long adminUserId, Long adminAuthCodeId) {
        this.adminUserId = adminUserId;
        this.adminAuthCodeId = adminAuthCodeId;
    }
}
