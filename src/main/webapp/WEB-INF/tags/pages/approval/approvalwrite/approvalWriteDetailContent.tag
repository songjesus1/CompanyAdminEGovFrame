<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>

<div class="grayOutlineSection">
    <text:text
        text="신청 상세"
        weight="BOLD"
        textSize="20" />
    <div class="horizontalInput">
        <text:text
            text="대상 자산"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <div class="verticalInput" style="align-items: start;">
            <button:primarybutton
                text="자산 검색/선택"
                componentSize="SMALL"
                disabled="false"
                onClick="ApprovalWritePage.openAssetSelectModal()" />
            <table class="cmm-table cmm-table--fixed" style="align-self: center;">
                <colgroup>
                    <col style="width: 120px;">   <%-- 자산번호 --%>
                    <col style="width: 100px;">  <%-- 품목 --%>
                    <col style="width: 150px;">  <%-- 모델명 --%>
                </colgroup>
                <thead>
                    <tr>
                        <th>자산번호</th>
                        <th>품목</th>
                        <th>모델명</th>
                    </tr>
                </thead>
                <tbody data-bind-list="selectedAssetInfo" data-empty-text="자산을 선택해주세요">
                    <template>
                        <tr class="cmm-table__row">
                            <td data-field="assetNumber"></td>
                            <td data-field="type"></td>
                            <td data-field="modelName"></td>
                        </tr>
                    </template>
                </tbody>
            </table>
        </div>
    </div>
    <div class="horizontalInput">
        <text:text
            text="희망 처리일"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <input:datepicker
            isRange="false"
            bindStart="targetCompletionDt"
            sizeType="FIX_SIZE"
            fixWidth="150"
            disabled="false"
            onSave="ApprovalWriteAssetSelectModal.onDateChange" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="상세 사유"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <input:textBox
            value=""
            placeholder="상세 신청 사유를 입력하세요"
            sizeType="FIX_SIZE"
            fixWidth="300"
            disabled="false"
            onInput="ApprovalWritePage.handleInput('reason', this.value)" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="비고"
            weight="BOLD"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <input:textBox
            value=""
            placeholder="비고를 입력하세요"
            sizeType="FIX_SIZE"
            fixWidth="300"
            disabled="false"
            onInput="ApprovalWritePage.handleInput('comment', this.value)" />
    </div>
</div>