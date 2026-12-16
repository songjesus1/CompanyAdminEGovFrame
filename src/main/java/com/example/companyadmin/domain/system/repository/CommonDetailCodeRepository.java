package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.system.dto.commoncode.DetailCodeInfoResponseDto;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface CommonDetailCodeRepository extends JpaRepository<CommonDetailCode, Long> {
    /** update */
    // 중복된 sort 이상인 기존 항목들의 sort를 1씩 뒤로 밀기 (영속성 컨텍스트 자동 초기화)
    @Modifying(clearAutomatically = true)
    @Query("UPDATE CommonDetailCode c " +
            "SET c.sort = c.sort + 1 " +
            "WHERE c.commonGroupCodeId = :groupCodeId " +
            "  AND c.sort >= :targetSort")
    void incrementSortFrom(@Param("groupCodeId") Long groupCodeId, @Param("targetSort") Long targetSort);

    //sort 수정 시 앞으로 당길 때 (newSort <= sort < oldSort 범위의 항목들을 +1)
    @Modifying(clearAutomatically = true)
    @Query("UPDATE CommonDetailCode c " +
            "SET c.sort = c.sort + 1 " +
            "WHERE c.commonGroupCodeId = :groupCodeId " +
            "  AND c.id <> :excludeId " +
            "  AND c.sort >= :newSort AND c.sort < :oldSort")
    void shiftSortDown(@Param("groupCodeId") Long groupCodeId,
                       @Param("excludeId") Long excludeId,
                       @Param("newSort") Long newSort,
                       @Param("oldSort") Long oldSort);

    //sort 수정 시 뒤로 보낼 때 (oldSort < sort <= newSort 범위의 항목들을 -1)
    @Modifying(clearAutomatically = true)
    @Query("UPDATE CommonDetailCode c " +
            "SET c.sort = c.sort - 1 " +
            "WHERE c.commonGroupCodeId = :groupCodeId " +
            "  AND c.id <> :excludeId " +
            "  AND c.sort > :oldSort AND c.sort <= :newSort")
    void shiftSortUp(@Param("groupCodeId") Long groupCodeId,
                     @Param("excludeId") Long excludeId,
                     @Param("oldSort") Long oldSort,
                     @Param("newSort") Long newSort);

    // 상세코드 삭제 시 사용할 쿼리
    // 삭제된 sort보다 큰(뒤에 있는) 동일 그룹 내 상세코드들의 sort를 1씩 앞으로 당기기
    @Modifying(clearAutomatically = true)
    @Query("UPDATE CommonDetailCode c " +
            "SET c.sort = c.sort - 1 " +
            "WHERE c.commonGroupCodeId = :groupCodeId " +
            "  AND c.sort > :deletedSort")
    void decrementSortAfter(@Param("groupCodeId") Long groupCodeId,
                            @Param("deletedSort") Long deletedSort);

    /** find */
    CommonDetailCode findByIdEquals(Long id);

    @Query("SELECT cd " +
            "FROM CommonDetailCode cd " +
            "JOIN CommonGroupCode cg ON cg.id = cd.commonGroupCodeId " +
            "WHERE cg.groupCodeId = :groupCodeId " +
            "   AND cd.detailCodeId = :detailCodeId ")
    CommonDetailCode findDetailCodeByDetailCodeId(
            @Param("detailCodeId")String detailCodeId,
            @Param("groupCodeId")String groupCodeId
    );

    @Query("SELECT cd " +
            "FROM CommonDetailCode cd " +
            "JOIN CommonGroupCode cg ON cg.id = cd.commonGroupCodeId " +
            "WHERE cd.id = :id " +
            "   AND cg.groupCodeId = :groupCodeId")
    CommonDetailCode validateGroupCode(@Param("id")Long id, @Param("groupCodeId")String groupCodeId);

    @Query("SELECT new com.example.companyadmin.domain.system.dto.commoncode.DetailCodeInfoResponseDto(" +
            "   cg.groupCodeId, " +
            "   cg.groupCodeName," +
            "   cd.detailCodeId, " +
            "   cd.detailCodeName, " +
            "   cd.sort, " +
            "   cd.useYn, " +
            "   cd.comment" +
            ")" +
            "FROM CommonDetailCode cd " +
            "JOIN CommonGroupCode cg ON cg.id = cd.commonGroupCodeId " +
            "WHERE cd.id = :id")
    DetailCodeInfoResponseDto searchDetailCodeInfo(@Param("id") Long id);

    //해당 그룹코드 내에 동일한 sort 번호가 이미 있는지 확인
    boolean existsByCommonGroupCodeIdAndSort(Long commonGroupCodeId, Long sort);

    /** list */
    List<CommonDetailCode> findByCommonGroupCodeIdEqualsOrderBySort(Long commonGroupCodeId);

    List<CommonDetailCode> findByCommonGroupCodeIdInAndUseYnOrderBySortAsc(Collection<Long> commonGroupCodeIds, String useYn);
}
