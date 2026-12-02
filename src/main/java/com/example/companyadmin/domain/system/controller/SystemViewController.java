package com.example.companyadmin.domain.system.controller;

import com.example.companyadmin.domain.system.service.SystemCommonCodeApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/system")
@RequiredArgsConstructor
public class SystemViewController {
    private final SystemCommonCodeApiService systemCommonCodeApiService;
}
