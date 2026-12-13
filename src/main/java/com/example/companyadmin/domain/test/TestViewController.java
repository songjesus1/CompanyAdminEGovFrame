package com.example.companyadmin.domain.test;

import com.example.companyadmin.global.enums.ComponentSize;
import com.example.companyadmin.global.enums.FontWeight;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestViewController {
    @GetMapping("/component")
    public String component(
            @RequestParam(defaultValue = "REGULAR") FontWeight weight,
            @RequestParam(defaultValue = "MEDIUM") ComponentSize componentSize,
            Model model
    ) {
        model.addAttribute("weight", weight);
        model.addAttribute("componentSize", componentSize);
        return "test/componentTest";
    }
}
