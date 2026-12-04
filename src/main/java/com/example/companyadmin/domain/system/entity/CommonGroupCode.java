package com.example.companyadmin.domain.system.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

@Entity
@Comment("공통그룹코드")
@Table(
    name = "common_group_code",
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

    @Comment("그룹코드 id")
    @Column(name = "group_code_id", nullable = false, length = 30)
    private String groupCodeId;

    @Comment("그룹코드 이름")
    @Column(name = "group_code_name", nullable = false, length = 30)
    private String groupCodeName;

    @Comment("그룹코드 설명")
    @Column(name = "comment", columnDefinition = "TEXT", nullable = false)
    private String comment;

    public CommonGroupCode(String groupCodeId, String groupCodeName, String comment) {
        this.groupCodeId = groupCodeId;
        this.groupCodeName = groupCodeName;
        this.comment = comment;
    }
}
