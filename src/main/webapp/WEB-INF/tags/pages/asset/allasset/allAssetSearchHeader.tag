<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="assetTypeGroupCode" value="<%= CommonCodeUtils.ASSET_TYPE_GROUP_CODE %>" />
<c:set var="assetStatusGroupCode" value="<%= CommonCodeUtils.ASSET_STATUS_GROUP_CODE %>" />

<div class="grayOutlineSection" style="flex-direction: row; align-items: end;">
    <div class="verticalInput">
        <text:text
            text="자산 분류"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:selector
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${assetTypeGroupCode}"
            bindValue="assetTypeCodeId"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onSelect="AllAssetPage.onSelectAssetType" />
    </div>
    <div class="verticalInput">
        <text:text
            text="상태"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:selector
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${assetStatusGroupCode}"
            bindValue="assetStatusCodeId"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onSelect="AllAssetPage.onSelectAssetStatus" />
    </div>
    <input:datepicker
        title="구매일"
        isRange="true"
        bindStart="searchStartDate"
        bindEnd="searchEndDate"
        sizeType="FIX_SIZE"
        fixWidth="200"
        disabled="false"
        onSave="AllAssetPage.onDateChange(searchStartDate, searchEndDate)" />
    <div class="verticalInput">
        <text:text
            text="자산번호/사용자"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:textfield
            componentSize="SMALL"
            type="text"
            value=""
            placeholder="자산번호 또는 현재 사용자명 입력"
            sizeType="FIX_SIZE"
            fixWidth="250"
            disabled="false"
            onInput="AllAssetPage.handleInput('keyword', this.value)" />
    </div>
    <button:primarybutton
        text="검색"
        componentSize="SMALL"
        sizeType="FIX_SIZE"
        fixWidth="100"
        disabled="false"
        onClick="" />
</div>