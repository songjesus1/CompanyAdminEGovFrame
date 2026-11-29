package com.example.companyadmin.global.common;

import lombok.Getter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
public class PageResponse<T> {

    private final List<T> content;      // 실제 데이터 목록
    private final int page;             // 현재 페이지 번호 (1부터 시작하도록 보정)
    private final int size;             // 페이지당 출력 개수
    private final long totalElements;   // 전체 데이터 건수
    private final int totalPages;       // 전체 페이지 수
    private final boolean first;        // 첫 페이지 여부
    private final boolean last;         // 마지막 페이지 여부

    public PageResponse(Page<T> pageData) {
        this.content = pageData.getContent();
        this.page = pageData.getNumber() + 1; // JPA 0-based -> 1-based 변환
        this.size = pageData.getSize();
        this.totalElements = pageData.getTotalElements();
        this.totalPages = pageData.getTotalPages();
        this.first = pageData.isFirst();
        this.last = pageData.isLast();
    }

    public static <T> PageResponse<T> of(Page<T> pageData) {
        return new PageResponse<>(pageData);
    }
}

