<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="myAssetPage" tagdir="/WEB-INF/tags/pages/asset/myasset" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="내 보유 자산"
            weight="BOLD"
            color="black"
            textSize="20" />

        <%-- 통계 부분 --%>
        <myAssetPage:myAssetStatContent/>

        <%-- 보유 자산 리스트 부분 --%>
        <myAssetPage:myAssetTableContent/>
    </div>

    <script src="/js/pages/asset/myAsset.js"></script>
</cmm:layout>