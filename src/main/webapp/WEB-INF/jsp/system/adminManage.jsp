<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>
<%@ taglib prefix="adminManagePage" tagdir="/WEB-INF/tags/pages/system/adminmanage" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="사원 및 권한 관리"
            weight="BOLD"
            color="black"
            textSize="20" />
        <div style="display: flex; gap: 10px; align-items: flex-start;">
            <%-- 사원 리스트 부분 --%>
            <adminManagePage:adminManageAdminListSection/>
            <%-- 사원 상세정보 부분 --%>
            <adminManagePage:adminManageAdminDetailSection/>
        </div>
    </div>

    <adminManagePage:adminManageAdminAddDialog/>

    <script src="/js/pages/system/adminManage.js"></script>
</cmm:layout>