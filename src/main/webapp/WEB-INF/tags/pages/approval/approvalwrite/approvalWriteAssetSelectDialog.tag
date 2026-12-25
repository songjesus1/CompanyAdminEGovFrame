<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="pagination" tagdir="/WEB-INF/tags/common/pagination" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="assetTypeGroupCode" value="<%= CommonCodeUtils.ASSET_TYPE_GROUP_CODE %>" />

<dialog:customDialog
        title="자산 검색 및 선택"
        bindOpen="isAssetSelectModalOpen"
        onClose="ApprovalWritePage.closeAssetSelectModal()">
        <div style="display: flex; flex-direction: column;">
            <div style="display: flex; gap: 10px; padding: 10px; justify-content: center; align-items: end;">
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
                        bindValue="typeCodeId"
                        sizeType="FIX_SIZE"
                        fixWidth="200"
                        disabled="false"
                        onSelect="ApprovalWriteAssetSelectModal.onSelectAssetType" />
                </div>
                <div class="verticalInput">
                    <text:text
                        text="모델명/자산번호"
                        weight="BOLD"
                        color="black"
                        textSize="16" />
                    <input:textfield
                        componentSize="SMALL"
                        type="text"
                        value=""
                        placeholder="검색어를 입력하세요"
                        sizeType="FIX_SIZE"
                        fixWidth="200"
                        disabled="false"
                        onInput="ApprovalWriteAssetSelectModal.handleInput('keyword', this.value)" />
                </div>
                <button:primarybutton
                    text="검색"
                    componentSize="SMALL"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalWritePage.getAssetList()" />
            </div>
            <div style="display: flex; justify-content: center; padding: 10px;">
                <table class="cmm-table cmm-table--fixed" style="align-self: center;">
                    <colgroup>
                        <col style="width: 40px;">   <%-- 선택 --%>
                        <col style="width: 150px;">  <%-- 자산 번호 --%>
                        <col style="width: 100px;">  <%-- 분류 --%>
                        <col style="width: 150px;">  <%-- 모델명 --%>
                        <col style="width: 70px;">  <%-- 상태 --%>
                    </colgroup>
                    <thead>
                        <tr>
                            <th>선택</th>
                            <th>자산 번호</th>
                            <th>분류</th>
                            <th>모델명</th>
                            <th>상태</th>
                        </tr>
                    </thead>
                    <tbody data-bind-list="assetList" data-empty-text="조회된 자산 리스트가 없습니다.">
                        <template>
                            <tr class="cmm-table__row">
                                <td>
                                    <input:radioButton
                                        bindValue="selectedAssetId"
                                        valueField="id"
                                        onClick="ApprovalWriteAssetSelectModal.selectAsset($(this).closest('tr').data('item'))"
                                    />
                                </td>
                                <td data-field="assetNumber"></td>
                                <td data-field="type"></td>
                                <td data-field="modelName"></td>
                                <td data-field="status"></td>
                            </tr>
                        </template>
                    </tbody>
                </table>
            </div>
            <div style="display: flex; justify-content: center; padding: 10px;">
                <%-- 페이지네이션 버튼 부분 --%>
                <pagination:pagination
                    bindPage="assetPagination"
                    onPageChange="ApprovalWriteAssetSelectModal.changePage" />
            </div>
            <%-- 버튼 리스트 --%>
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="취소"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalWritePage.closeAssetSelectModal()" />
                <button:primarybutton
                    text="선택 완료"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    bindDisabled="selectedAssetId"
                    onClick="ApprovalWritePage.getAssetDetail()" />
            </div>
        </div>
</dialog:customDialog>