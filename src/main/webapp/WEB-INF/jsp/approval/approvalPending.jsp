<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="approvalPendingPage" tagdir="/WEB-INF/tags/pages/approval/approvalpending" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="결재 대기함"
            weight="BOLD"
            color="black"
            textSize="20" />
        <%-- 검색 부분 --%>
        <approvalPendingPage:approvalPendingSearchHeader/>
        <%-- 반려/승인 버튼 부분 --%>
        <approvalPendingPage:approvalPendingMenuContent/>
        <%-- 결재 대기함 리스트 부분 --%>
        <approvalPendingPage:approvalPendingTableContent/>
    </div>

    <%-- 결재 문서 상세 정보 다이얼로그 --%>
    <approvalPendingPage:approvalPendingDetailDialog/>

    <%-- 결재 문서 반려 다이얼로그 --%>
    <approvalPendingPage:approvalPendingRejectDialog/>

    <%-- 결재 문서 승인 다이얼로그 --%>
    <approvalPendingPage:approvalPendingApprovalDialog/>

    <script src="/js/pages/approval/approvalPending.js"></script>
</cmm:layout>