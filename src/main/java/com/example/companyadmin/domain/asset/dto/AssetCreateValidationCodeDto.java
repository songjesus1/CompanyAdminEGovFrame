package com.example.companyadmin.domain.asset.dto;

import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AssetCreateValidationCodeDto {
    private CommonDetailCode typeCode;
    private CommonDetailCode statusCode;
    private CommonDetailCode warrantyPeriodCode;
}
