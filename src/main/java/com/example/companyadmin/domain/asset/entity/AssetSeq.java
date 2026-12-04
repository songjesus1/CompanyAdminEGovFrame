package com.example.companyadmin.domain.asset.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

@Entity
@Comment("자산번호 관리 테이블")
@Table(
        name = "asset_seq"
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AssetSeq {
    @Id
    @Column(name = "seq_key", length = 20, nullable = false)
    private String seqKey;

    @Column(name = "current_number", nullable = false)
    private Integer currentNumber = 0;

    @Column(name = "modified_dt", nullable = false)
    private LocalDateTime modifiedDt;

    public AssetSeq(String seqKey, Integer currNo) {
        this.seqKey = seqKey;
        this.currentNumber = currNo;
        this.modifiedDt = LocalDateTime.now();
    }

    public int nextNumber() {
        this.currentNumber += 1;
        this.modifiedDt = LocalDateTime.now();
        return this.currentNumber;
    }
}
