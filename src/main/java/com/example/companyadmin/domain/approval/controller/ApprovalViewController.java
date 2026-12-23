package com.example.companyadmin.domain.approval.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/approval")
@RequiredArgsConstructor
public class ApprovalViewController {
    //기안문 작성
    @GetMapping("/write")
    public String approvalWriteJsp(Model model) {
        return "approval/approvalWrite";
    }

    //결재 대기함
    @GetMapping("/pending")
    public String approvalPendingJsp(Model model) {
        return "approval/approvalPending";
    }

    //내 기안/결재 이력
    @GetMapping("/history")
    public String approvalHistoryJsp(Model model) {
        return "approval/approvalHistory";
    }
}
