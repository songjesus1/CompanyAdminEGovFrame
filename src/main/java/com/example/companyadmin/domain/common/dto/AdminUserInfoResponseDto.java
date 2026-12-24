package com.example.companyadmin.domain.common.dto;

import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "대시보드 최근 결재 진행 현황 응답 DTO")
public record AdminUserInfoResponseDto (
        @Schema(description = "이름", example = "홍길동")
        String name,

        @Schema(description = "부서", example = "인사팀")
        String department,

        @Schema(description = "이름 + 부서", example = "홍길동/인사팀")
        String userInfo
){
        public static AdminUserInfoResponseDto from(AdminUser adminUser, CommonDetailCode departmentCode){
                return new AdminUserInfoResponseDto(
                        adminUser.getName(),
                        departmentCode.getDetailCodeName(),
                        adminUser.getName() + "/" + departmentCode.getDetailCodeName()
                );
        }
}
