package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommonGroupCodeRepository extends JpaRepository<CommonGroupCode, Long> {
    /** find */
    CommonGroupCode findByIdEquals(Long id);

    CommonGroupCode findByGroupCodeIdEquals(String groupCodeId);

    /** list */
    List<CommonGroupCode> findByGroupCodeIdIn(List<String> groupCodeIds);

    @Query("SELECT g FROM CommonGroupCode g " +
            "WHERE (:keyword IS NULL OR :keyword = '' " +
            "   OR LOWER(g.groupCodeId) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(g.groupCodeName) LIKE LOWER(CONCAT('%', :keyword, '%'))) ")
    List<CommonGroupCode> searchGroupCodes(@Param("keyword") String keyword);
}
