package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.system.entity.AdminUserAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdminUserAuthRepository extends JpaRepository<AdminUserAuth, Long> {
    @Query("SELECT c.detailCodeId " +
            "FROM AdminUserAuth a " +
            "JOIN CommonDetailCode c ON a.adminAuthCodeId = c.id " +
            "WHERE a.adminUserId = :adminUserId " +
            "  AND c.useYn = 'Y'")
    List<String> findAuthCodesByAdminUserId(@Param("adminUserId") Long adminUserId);
}
