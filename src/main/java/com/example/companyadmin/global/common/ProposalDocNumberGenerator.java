package com.example.companyadmin.global.common;

import com.example.companyadmin.domain.approval.entity.ProposalSeq;
import com.example.companyadmin.domain.approval.repository.ProposalSeqRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class ProposalDocNumberGenerator {
    private final ProposalSeqRepository proposalSeqRepository;

    public ProposalDocNumberGenerator(ProposalSeqRepository proposalSeqRepository) {
        this.proposalSeqRepository = proposalSeqRepository;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public String generateProposalDocNo() {
        int year = LocalDate.now().getYear();
        String seqKey = "Proposal_" + year;

        ProposalSeq seq = proposalSeqRepository.findByIdForUpdate(seqKey)
                .orElseGet(() -> createInitialSeqSafely(seqKey));

        int nextNo = seq.nextNumber();
        if (nextNo > 99999) {
            throw new IllegalStateException(year + "년 기안문 문서 채번 한도(99,999건)를 초과했습니다.");
        }

        // 영속성 컨텍스트 변경 감지(Dirty Checking)로 트랜잭션 커밋 시 UPDATE 반영
        return String.format("AST-%d-%05d", year, nextNo);
    }

    private ProposalSeq createInitialSeqSafely(String seqKey) {
        try {
            return proposalSeqRepository.saveAndFlush(new ProposalSeq(seqKey, 0));
        } catch (DataIntegrityViolationException e) {
            return proposalSeqRepository.findByIdForUpdate(seqKey)
                    .orElseThrow(() -> e);
        }
    }
}
