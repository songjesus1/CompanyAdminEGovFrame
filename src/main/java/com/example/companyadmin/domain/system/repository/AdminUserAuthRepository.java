package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.system.entity.AdminUserAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdminUserAuthRepository extends JpaRepository<AdminUserAuth, Long> {
    /** delete */
    @Modifying(flushAutomatically = true)
    @Query("DELETE FROM AdminUserAuth a " +
            "WHERE a.adminUserId = :adminUserId")
    void deleteByAdminUserId(@Param("adminUserId") Long adminUserId);

    /** list */
    List<AdminUserAuth> findByAdminUserId(Long adminUserId);

    @Query("SELECT a.adminAuthCodeId " +
            "FROM AdminUserAuth a " +
            "WHERE a.adminUserId = :adminUserId")
    List<Long> findAuthCodeIdsByAdminUserId(@Param("adminUserId") Long adminUserId);

    @Query("SELECT c.detailCodeId " +
            "FROM AdminUserAuth a " +
            "JOIN CommonDetailCode c ON a.adminAuthCodeId = c.id " +
            "WHERE a.adminUserId = :adminUserId " +
            "  AND c.useYn = 'Y'")
    List<String> findAuthCodesByAdminUserId(@Param("adminUserId") Long adminUserId);

    @Query("SELECT c.detailCodeName " +
            "FROM AdminUserAuth a " +
            "JOIN CommonDetailCode c ON a.adminAuthCodeId = c.id " +
            "WHERE a.adminUserId = :adminUserId " +
            "  AND c.useYn = 'Y' " +
            "ORDER BY c.sort ASC ")
    List<String> findAdminMenuList(@Param("adminUserId") Long adminUserId);
}
