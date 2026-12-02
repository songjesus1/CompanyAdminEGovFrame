package com.example.companyadmin.domain.system.dto.admin;

import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AdminValidationCodeDto {
    private CommonDetailCode departmentDetailCode;
    private CommonDetailCode jobGradeDetailCode;
    private CommonDetailCode authGroupDetailCode;
}
