<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="proposalDocumentTypeGroupCode" value="<%= CommonCodeUtils.PROPOSAL_DOCUMENT_TYPE %>" />

<div class="grayOutlineSection">
    <text:text
        text="결재선 지정"
        weight="BOLD"
        textSize="20" />
    <div class="horizontalInput">
        <text:text
            text="문서 종류"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <input:selector
            placeholder="문서 종류를 선택하세요"
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${proposalDocumentTypeGroupCode}"
            bindValue="docTypeCodeId"
            sizeType="FIX_SIZE"
            fixWidth="200"
            disabled="false"
            onSelect="ApprovalWritePage.onSelectDocType" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="기안자"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <text:text
            text=""
            bindText="userInfo.userInfo" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="기안일"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <text:text
            text=""
            bindText="today" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="제목"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <div style="flex: 1;">
            <input:textfield
                componentSize="SMALL"
                type="text"
                value=""
                placeholder="신청 제목을 입력하세요"
                sizeType="FILL_MAX_SIZE"
                disabled="false"
                maxLength="100"
                onInput="ApprovalWritePage.handleInput('title', this.value)" />
        </div>
    </div>
</div>