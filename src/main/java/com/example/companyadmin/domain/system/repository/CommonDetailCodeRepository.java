package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommonDetailCodeRepository extends JpaRepository<CommonDetailCode, Long> {
    List<CommonDetailCode> findByCommonGroupCodeIdEqualsOrderBySort(Long commonGroupCodeId);

    //해당 그룹코드 내에 동일한 sort 번호가 이미 있는지 확인
    boolean existsByCommonGroupCodeIdAndSort(Long commonGroupCodeId, Long sort);

    // 중복된 sort 이상인 기존 항목들의 sort를 1씩 뒤로 밀기 (영속성 컨텍스트 자동 초기화)
    @Modifying(clearAutomatically = true)
    @Query("UPDATE CommonDetailCode c " +
            "SET c.sort = c.sort + 1 " +
            "WHERE c.commonGroupCodeId = :groupCodeId " +
            "  AND c.sort >= :targetSort")
    void incrementSortFrom(@Param("groupCodeId") Long groupCodeId, @Param("targetSort") Long targetSort);
}
