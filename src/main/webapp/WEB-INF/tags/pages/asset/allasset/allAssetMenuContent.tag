<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>

<div style="display: flex; justify-content: space-between;">
    <%-- 선택 항목 상태 변경 부분 --%>
    <div style="display: flex; gap: 10px; align-items: center;">
        <text:text
            text="선택 항목 상태 변경"
            weight="MEDIUM"
            color="black"
            textSize="16" />
        <input:selector
            valueField="id"
            labelField="detailCodeName"
            bindOptions="updateTargetAssetStatusCodeList"
            bindValue="updateTargetAssetStatusCodeId"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onSelect="AllAssetPage.onSelectUpdateTargetAssetStatus" />
        <button:primarybutton
            text="적용"
            componentSize="SMALL"
            sizeType="FIX_SIZE"
            fixWidth="100"
            disabled="false"
            bindDisabled="isAssetIdSelectDisable"
            onClick="AllAssetPage.openUpdateStatusModal()" />
    </div>
    <%-- 엑셀 다운로드 및 신규 자산 등록 부분 --%>
    <div style="display: flex; gap: 10px; align-items: center;">
        <button:outlinedButton
            text="현재 페이지 엑셀 다운로드"
            disabled="false"
            onClick="AllAssetPage.assetListExcelDownload('Y')" />
        <button:outlinedButton
            text="전체 페이지 엑셀 다운로드"
            disabled="false"
            onClick="AllAssetPage.assetListExcelDownload('N')" />
        <button:primarybutton
            text="신규 자산 등록"
            disabled="false"
            onClick="AllAssetPage.openCreateAssetModal()" />
    </div>
</div>