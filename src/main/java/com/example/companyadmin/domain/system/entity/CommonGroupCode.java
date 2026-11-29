package com.example.companyadmin.domain.system.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "common_group_code",
    comment = "공통그룹코드",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_common_group_code_group_code_id", columnNames = "group_code_id")
    }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CommonGroupCode extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "group_code_id", comment="그룹코드 id", nullable = false, length = 30)
    private String groupCodeId;

    @Column(name = "group_code_name", comment="그룹코드 이름", nullable = false, length = 30)
    private String groupCodeName;

    @Column(name = "comment", comment="그룹코드 설명", columnDefinition = "TEXT", nullable = false)
    private String comment;

    public CommonGroupCode(String groupCodeId, String groupCodeName, String comment) {
        this.groupCodeId = groupCodeId;
        this.groupCodeName = groupCodeName;
        this.comment = comment;
    }
}
