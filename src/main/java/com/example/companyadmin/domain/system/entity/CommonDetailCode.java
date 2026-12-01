package com.example.companyadmin.domain.system.entity;

import com.example.companyadmin.domain.system.dto.UpdateDetailCodeRequestDto;
import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "common_detail_code",
    comment = "공통상세코드",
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

    @Column(name = "detail_code_id", comment="상세코드 id", nullable = false, length = 30)
    private String detailCodeId;

    @Column(name = "detail_code_name", comment="상세코드 이름", nullable = false, length = 30)
    private String detailCodeName;

    @Column(name = "common_group_code_id", comment="그룹코드 id")
    private Long commonGroupCodeId;

    @Column(name = "sort", comment="상세코드 정렬")
    private Long sort;

    @Column(name = "use_yn", comment="사용여부", nullable = false, length = 2)
    private String useYn;

    @Column(name = "comment", comment="상세코드 설명", columnDefinition = "TEXT", nullable = false)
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
