package com.example.companyadmin.global.common;

import com.example.companyadmin.domain.asset.entity.AssetSeq;
import com.example.companyadmin.domain.asset.repository.AssetSeqRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class AssetNumberGenerator {

    private final AssetSeqRepository assetSeqRepository;

    public AssetNumberGenerator(AssetSeqRepository assetSeqRepository) {
        this.assetSeqRepository = assetSeqRepository;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public String generateAssetNo() {
        int year = LocalDate.now().getYear();
        String seqKey = "ASSET_" + year;

        AssetSeq seq = assetSeqRepository.findByIdForUpdate(seqKey)
                .orElseGet(() -> createInitialSeqSafely(seqKey));

        int nextNo = seq.nextNumber();
        if (nextNo > 99999) {
            throw new IllegalStateException(year + "년 자산 채번 한도(99,999건)를 초과했습니다.");
        }

        // 영속성 컨텍스트 변경 감지(Dirty Checking)로 트랜잭션 커밋 시 UPDATE 반영
        return String.format("AST-%d-%05d", year, nextNo);
    }

    private AssetSeq createInitialSeqSafely(String seqKey) {
        try {
            return assetSeqRepository.saveAndFlush(new AssetSeq(seqKey, 0));
        } catch (DataIntegrityViolationException e) {
            return assetSeqRepository.findByIdForUpdate(seqKey)
                    .orElseThrow(() -> e);
        }
    }
}
