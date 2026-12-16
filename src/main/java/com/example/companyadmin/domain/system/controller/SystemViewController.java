package com.example.companyadmin.domain.system.controller;

import com.example.companyadmin.domain.system.service.SystemCommonCodeApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/system")
@RequiredArgsConstructor
public class SystemViewController {
    private final SystemCommonCodeApiService systemCommonCodeApiService;

    @GetMapping("/code")
    public String commonCodeJsp(Model model) {
        return "system/commonCode";
    }

    @GetMapping("/user")
    public String adminManageJsp(Model model){
        return "system/adminManage";
    }
}
