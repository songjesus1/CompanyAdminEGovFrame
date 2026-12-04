package com.example.companyadmin.domain.approval.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

@Entity
@Comment("기안문 문서번호 관리 테이블")
@Table(
        name = "proposal_seq"
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProposalSeq {
    @Id
    @Column(name = "seq_key", length = 20, nullable = false)
    private String seqKey;

    @Column(name = "current_number", nullable = false)
    private Integer currentNumber = 0;

    @Column(name = "modified_dt", nullable = false)
    private LocalDateTime modifiedDt;

    public ProposalSeq(String seqKey, Integer currNo) {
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
