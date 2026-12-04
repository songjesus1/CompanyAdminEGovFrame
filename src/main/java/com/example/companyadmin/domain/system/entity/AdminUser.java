package com.example.companyadmin.domain.system.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

@Entity
@Comment("관리자 유저")
@Table(
    name = "admin_user",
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

    @Comment("사번")
    @Column(name = "user_number", nullable = false, length = 30)
    private String userNumber;

    @Comment("이름")
    @Column(name = "name", nullable = false, length = 30)
    private String name;

    @Comment("비밀번호")
    @Column(name = "password", nullable = false, length = 256)
    private String password;

    @Comment("사용여부")
    @Column(name = "use_yn", nullable = false, length = 2)
    private String useYn;

    @Comment("부서 상세코드 id")
    @Column(name = "department_code_id")
    private Long departmentCodeId;

    @Comment("직급 상세코드 id")
    @Column(name = "job_grade_code_id")
    private Long jobGradeCodeId;

    @Comment("권한 그룹 상세코드 id")
    @Column(name = "auth_group_code_id")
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
