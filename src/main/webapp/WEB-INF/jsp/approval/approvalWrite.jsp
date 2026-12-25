<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="approvalWritePage" tagdir="/WEB-INF/tags/pages/approval/approvalwrite" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="기안문 작성"
            weight="BOLD"
            color="black"
            textSize="20" />

        <%-- 제목(결재선 지정) 부분 --%>
        <approvalWritePage:approvalWriteTitleContent/>

        <%-- 신청 상세 부분 --%>
        <approvalWritePage:approvalWriteDetailContent/>

        <%-- 첨부파일 부분 --%>
        <approvalWritePage:approvalWriteFileInputContent/>

        <div style="display:flex; justify-content:center; ">
            <button:primarybutton
                text="결재 상신"
                bindDisabled="isValid"
                onClick="ApprovalWritePage.createProposal()" />
        </div>
    </div>

    <%-- 자산 검색 및 선택 다이얼로그 --%>
    <approvalWritePage:approvalWriteAssetSelectDialog/>

    <script src="/js/pages/approval/approvalWrite.js"></script>
</cmm:layout>