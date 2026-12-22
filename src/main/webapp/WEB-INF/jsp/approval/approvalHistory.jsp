<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="approvalHistoryPage" tagdir="/WEB-INF/tags/pages/approval/approvalhistory" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="내 기안 / 결재 이력"
            weight="BOLD"
            color="black"
            textSize="20" />
        <%-- 검색 부분 --%>
        <approvalHistoryPage:approvalHistorySearchHeader/>
        <%-- 기안/결재 이력 테이블 부분 --%>
        <approvalHistoryPage:approvalHistoryTableContent/>
    </div>

    <script src="/js/pages/approval/approvalHistory.js"></script>
</cmm:layout>