package com.example.companyadmin.domain.system.dto;

import com.example.companyadmin.domain.system.entity.CommonGroupCode;

public record GroupCodeListResponseDto (
      Long id,
      String groupCodeId,
      String groupCodeName
){
    public static GroupCodeListResponseDto from(CommonGroupCode entity) {
        return new GroupCodeListResponseDto(
                entity.getId(),
                entity.getGroupCodeId(),
                entity.getGroupCodeName()
        );
    }
}
