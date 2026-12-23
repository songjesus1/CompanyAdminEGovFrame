<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="기안문 작성"
            weight="BOLD"
            color="black"
            textSize="20" />
    </div>

    <script src="/js/pages/approval/approvalWrite.js"></script>
</cmm:layout>