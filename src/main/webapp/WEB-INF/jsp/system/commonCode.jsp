<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>
<%@ taglib prefix="commonCodePage" tagdir="/WEB-INF/tags/pages/system/commoncode" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="공통코드 관리"
            weight="BOLD"
            color="black"
            textSize="20" />
        <div style="display: flex; gap: 10px;">
            <%-- 그룹코드 목록 --%>
            <commonCodePage:commonGroupCodeSection/>
            <%-- 상세코드 목록 --%>
            <commonCodePage:commonDetailCodeSection/>
        </div>
    </div>

    <%-- 공통코드 그룹 추가--%>
    <commonCodePage:commonGroupCodeAddDialog/>
    <%-- 상세코드 추가 --%>
    <commonCodePage:commonDetailCodeAddDialog/>
    <%-- 상세코드 수정 --%>
    <commonCodePage:commonDetailCodeModifyDialog/>
    <%-- 상세코드 삭제 --%>
    <commonCodePage:commonDetailCodeDeleteDialog/>

    <script src="/js/pages/system/commonCode.js"></script>
</cmm:layout>