<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="approvalStatusGroupCode" value="<%= CommonCodeUtils.APPROVAL_STATUS %>" />
<c:set var="draftApprovalTypeGroupCode" value="<%= CommonCodeUtils.DRAFT_APPROVAL_TYPE %>" />

<div class="grayOutlineSection" style="flex-direction: row; align-items: end;">
    <div class="verticalInput">
        <text:text
            text="구분"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:selector
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${draftApprovalTypeGroupCode}"
            bindValue="approvalTypeCodeId"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onSelect="ApprovalHistoryPage.onSelectApprovalType" />
    </div>
    <input:datepicker
        title="기안일"
        isRange="true"
        bindStart="proposalCreatedStartAt"
        bindEnd="proposalCreatedEndAt"
        sizeType="FIX_SIZE"
        fixWidth="200"
        disabled="false"
        onSave="ApprovalHistoryPage.onDateChange" />
    <div class="verticalInput">
        <text:text
            text="문서 상태"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:selector
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${approvalStatusGroupCode}"
            bindValue="approvalStatusCodeId"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onSelect="ApprovalHistoryPage.onSelectApprovalStatus" />
    </div>
    <div class="verticalInput">
        <text:text
            text="제목/번호"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:textfield
            componentSize="SMALL"
            type="text"
            value=""
            placeholder="제목 또는 번호 입력"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onInput="ApprovalHistoryPage.handleInput('keyword', this.value)" />
    </div>
    <button:primarybutton
        text="조회"
        componentSize="SMALL"
        sizeType="FIX_SIZE"
        fixWidth="100"
        disabled="false"
        onClick="ApprovalHistoryPage.getApprovalHistoryList()" />
</div>