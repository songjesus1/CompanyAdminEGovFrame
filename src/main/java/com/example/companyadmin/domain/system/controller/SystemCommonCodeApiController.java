package com.example.companyadmin.domain.system.controller;

import com.example.companyadmin.domain.system.dto.GroupCodeListResponseDto;
import com.example.companyadmin.domain.system.service.SystemService;
import com.example.companyadmin.global.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/system/codes")
@RequiredArgsConstructor
public class SystemCommonCodeApiController {
    private final SystemService systemService;

    @GetMapping("/group-code-list")
    public ResponseEntity<ApiResponse<List<GroupCodeListResponseDto>>> getGroupCodeList(String keyword){
        List<GroupCodeListResponseDto> groupCodeList = systemService.getGroupCodeList(keyword);
        return ResponseEntity.ok(ApiResponse.ok(groupCodeList));
    }
}
