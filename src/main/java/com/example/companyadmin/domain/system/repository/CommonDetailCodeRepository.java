package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommonDetailCodeRepository extends JpaRepository<CommonDetailCode, Long> {
    List<CommonDetailCode> findByCommonGroupCodeIdEqualsOrderBySort(Long commonGroupCodeId);
}
