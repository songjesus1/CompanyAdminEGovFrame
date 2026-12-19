package com.example.companyadmin.domain.asset.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/asset")
@RequiredArgsConstructor
public class AssetManagerViewController {
    //전체 자산 대장
    @GetMapping("/all")
    public String allAssetJsp(Model model) {
        return "asset/allAsset";
    }
}
