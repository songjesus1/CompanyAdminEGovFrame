<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="proposalDocumentTypeGroupCode" value="<%= CommonCodeUtils.PROPOSAL_DOCUMENT_TYPE %>" />

<div class="grayOutlineSection" style="flex-direction: row; align-items: end;">
    <div class="verticalInput">
        <text:text
            text="문서 종류"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:selector
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${proposalDocumentTypeGroupCode}"
            bindValue="docTypeCodeId"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onSelect="ApprovalPendingPage.onSelectDocType" />
    </div>
    <input:datepicker
        title="기안일"
        isRange="true"
        bindStart="createdStartAt"
        bindEnd="createdEndAt"
        sizeType="FIX_SIZE"
        fixWidth="200"
        disabled="false"
        onSave="ApprovalPendingPage.onDateChange" />
    <div class="verticalInput">
        <text:text
            text="기안자"
            weight="BOLD"
            color="black"
            textSize="16" />
        <input:textfield
            componentSize="SMALL"
            type="text"
            value=""
            placeholder="기안자명 입력"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onInput="ApprovalPendingPage.handleInput('keyword', this.value)" />
    </div>
    <button:primarybutton
        text="검색"
        componentSize="SMALL"
        sizeType="FIX_SIZE"
        fixWidth="100"
        disabled="false"
        onClick="ApprovalPendingPage.getPendingList()" />
</div>