package com.example.companyadmin.domain.system.entity;

import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

@Entity
@Comment("공통상세코드")
@Table(
    name = "common_detail_code",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_common_detail_code_detail_code_id", columnNames = "detail_code_id")
    },
    indexes = {
        @Index(name = "idx_common_group_code_id", columnList = "common_group_code_id"),
        @Index(name = "idx_sort", columnList = "sort"),
    }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CommonDetailCode extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Comment("상세코드 id")
    @Column(name = "detail_code_id", nullable = false, length = 30)
    private String detailCodeId;

    @Comment("상세코드 이름")
    @Column(name = "detail_code_name", nullable = false, length = 30)
    private String detailCodeName;

    @Comment("그룹코드 id")
    @Column(name = "common_group_code_id")
    private Long commonGroupCodeId;

    @Comment("상세코드 정렬")
    @Column(name = "sort")
    private Long sort;

    @Comment("사용여부")
    @Column(name = "use_yn", nullable = false, length = 2)
    private String useYn;

    @Comment("상세코드 설명")
    @Column(name = "comment", columnDefinition = "TEXT", nullable = false)
    private String comment;

    public CommonDetailCode(String detailCodeId, String detailCodeName, Long commonGroupCodeId, Long sort, String useYn, String comment) {
        this.detailCodeId = detailCodeId;
        this.detailCodeName = detailCodeName;
        this.commonGroupCodeId = commonGroupCodeId;
        this.sort = sort;
        this.useYn = useYn;
        this.comment = comment;
    }

    public void update(String detailCodeName, Long sort, String useYn, String comment){
        this.detailCodeName = detailCodeName;
        this.sort = sort;
        this.useYn = useYn;
        this.comment = comment;
    }
}
