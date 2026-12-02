package com.example.companyadmin.domain.system.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "admin_user",
    comment = "관리자 유저",
    uniqueConstraints = {
            @UniqueConstraint(name = "uk_admin_user_user_number", columnNames = "user_number")
    },
    indexes = {
        @Index(name = "idx_department_code_id", columnList = "department_code_id"),
        @Index(name = "idx_job_grade_code_id", columnList = "job_grade_code_id"),
        @Index(name = "idx_auth_group_code_id", columnList = "auth_group_code_id"),
        @Index(name = "idx_user_number", columnList = "user_number"),
    }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AdminUser extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_number", comment="사번", nullable = false, length = 30)
    private String userNumber;

    @Column(name = "name", comment="이름", nullable = false, length = 30)
    private String name;

    @Column(name = "password", comment="비밀번호", nullable = false, length = 256)
    private String password;

    @Column(name = "use_yn", comment="사용여부", nullable = false, length = 2)
    private String useYn;

    @Column(name = "department_code_id", comment="부서 상세코드 id")
    private Long departmentCodeId;

    @Column(name = "job_grade_code_id", comment="직급 상세코드 id")
    private Long jobGradeCodeId;

    @Column(name = "auth_group_code_id", comment="권한 그룹 상세코드 id")
    private Long authGroupCodeId;

    public AdminUser(String userNumber, String name, String password, String useYn, Long departmentCodeId, Long jobGradeCodeId, Long authGroupCodeId) {
        this.userNumber = userNumber;
        this.name = name;
        this.password = password;
        this.useYn = useYn;
        this.departmentCodeId = departmentCodeId;
        this.jobGradeCodeId = jobGradeCodeId;
        this.authGroupCodeId = authGroupCodeId;
    }

    public void update(String useYn, Long departmentCodeId, Long jobGradeCodeId, Long authGroupCodeId){
        this.useYn = useYn;
        this.departmentCodeId = departmentCodeId;
        this.jobGradeCodeId = jobGradeCodeId;
        this.authGroupCodeId = authGroupCodeId;
    }
}
