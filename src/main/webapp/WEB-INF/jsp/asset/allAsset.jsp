<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>
<%@ taglib prefix="allAssetPage" tagdir="/WEB-INF/tags/pages/asset/allasset" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="전체 자산 대장"
            weight="BOLD"
            color="black"
            textSize="20" />
        <%-- 검색 부분 --%>
        <allAssetPage:allAssetSearchHeader/>
        <%-- 자산 상태 변경, 엑셀 다운로드, 신규 자산 등록 부분 --%>
        <allAssetPage:allAssetMenuContent/>
        <%-- 자산 목록 테이블 및 페이지네이션 부분 --%>
        <allAssetPage:allAssetListTableContent/>
    </div>

    <%-- 선택 항목 상태 변경 다이얼로그 --%>
    <allAssetPage:allAssetUpdateStatusDialog/>

    <%-- 신규 자산 등록 다이얼로그 --%>
    <allAssetPage:assetCreateDialog/>

    <%-- 자산 수정 다이얼로그 --%>
    <allAssetPage:assetModifyDialog/>

    <%-- 자산 삭제 다이얼로그 --%>
    <allAssetPage:assetDeleteDialog/>

    <%-- 에러 다이얼로그 --%>
    <allAssetPage:allAssetErrorDialog/>

    <script src="/js/pages/asset/allAsset.js"></script>
</cmm:layout>