package com.example.companyadmin.domain.asset.repository;

import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto;
import com.example.companyadmin.domain.asset.entity.Asset;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    /** update */
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Asset a
        SET a.statusCodeId = (
            SELECT target.id
            FROM CommonDetailCode target
            WHERE target.detailCodeId = (
                CASE (SELECT doc.detailCodeId FROM CommonDetailCode doc WHERE doc.id = :docTypeCodeId)
                    WHEN 'ACQ' THEN 'USING'
                    WHEN 'RET' THEN 'DISCARD'
                    WHEN 'REP' THEN 'REPAIR'
                    ELSE NULL
                END
            )
        )
        WHERE a.id = :id
          AND EXISTS (
              SELECT 1 FROM CommonDetailCode doc
              WHERE doc.id = :docTypeCodeId
                AND doc.detailCodeId IN ('ACQ', 'RET', 'REP')
          )
    """)
    void updateAssetStaus(@Param("id")Long id, @Param("docTypeCodeId")Long docTypeCodeId);

    /** find */
    Asset findByIdEquals(Long id);

    /** list */
    @Query(
            "SELECT new com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto(" +
                    "a.id, " +
                    "a.assetNumber, " +
                    "tc.detailCodeName, " +
                    "a.modelName, " +
                    "sc.detailCodeName " +
                    ")" +
            "FROM Asset a " +
            "LEFT JOIN CommonDetailCode sc ON sc.id = a.statusCodeId " +
            "LEFT JOIN CommonDetailCode tc ON tc.id = a.typeCodeId " +
            "WHERE sc.detailCodeId = (CASE WHEN :docTypeCodeId = 'ACQ' THEN 'REMAIN' ELSE 'USING' END) AND " +
                    "(:typeCodeId = 0L OR a.typeCodeId = :typeCodeId) AND " +
                    "(:keyword IS NULL OR :keyword = '' " +
                    "       OR LOWER(a.modelName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
                    "       OR LOWER(a.assetNumber) LIKE LOWER(CONCAT('%', :keyword, '%')))"
    )
    Page<ProposalWriteAssetResponseDto> searchProposalWriteAsset(
            @Param("docTypeCodeId")String docTypeCodeId,
            @Param("typeCodeId")Long typeCodeId,
            @Param("keyword")String keyword,
            Pageable pageable
    );
}
