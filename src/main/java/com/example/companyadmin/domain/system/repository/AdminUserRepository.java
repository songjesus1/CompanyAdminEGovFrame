package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.system.entity.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
    AdminUser findByIdEquals(Long id);

    AdminUser findByUserNumberEqualsAndUseYnEquals(String userNumber, String useYn);
}
