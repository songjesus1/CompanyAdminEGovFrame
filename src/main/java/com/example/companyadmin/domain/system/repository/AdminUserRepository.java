package com.example.companyadmin.domain.system.repository;

import com.example.companyadmin.domain.asset.dto.AssetManagerAdminSearchListResponseDto;
import com.example.companyadmin.domain.system.dto.admin.AdminUserListResponseDto;
import com.example.companyadmin.domain.system.entity.AdminUser;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
    /** stat */
    Long countByUserNumberEquals(String userNumber);

    /** find */
    AdminUser findByIdEquals(Long id);

    AdminUser findByUserNumberEqualsAndUseYnEquals(String userNumber, String useYn);

    /** list */
    @Query(
            "SELECT new com.example.companyadmin.domain.asset.dto.AssetManagerAdminSearchListResponseDto(" +
                    "u.id, " +
                    "u.name, " +
                    "dc.detailCodeName " +
                    ")" +
            "FROM AdminUser u " +
            "LEFT JOIN CommonDetailCode dc ON dc.id = u.departmentCodeId " +
            "WHERE (:keyword IS NULL OR :keyword = '' " +
            "   OR LOWER(u.name) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "ORDER BY u.id DESC"
    )
    List<AssetManagerAdminSearchListResponseDto> searchAssetManagerList(@Param("keyword") String keyword);

    @Query("SELECT new com.example.companyadmin.domain.system.dto.admin.AdminUserListResponseDto( " +
            "   u.id, " +
            "   u.userNumber, " +
            "   u.name, " +
            "   dc.detailCodeName, " +
            "   jc.detailCodeName, " +
            "   ac.detailCodeName " +
            ") " +
            "FROM AdminUser u " +
            "LEFT JOIN CommonDetailCode dc ON dc.id = u.departmentCodeId " +
            "LEFT JOIN CommonDetailCode jc ON jc.id = u.jobGradeCodeId " +
            "LEFT JOIN CommonDetailCode ac ON ac.id = u.authGroupCodeId " +
            "WHERE (:keyword IS NULL OR :keyword = '' " +
            "   OR LOWER(u.userNumber) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(u.name) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<AdminUserListResponseDto> searchAdminUserList(@Param("keyword") String keyword, Pageable pageable);
}
