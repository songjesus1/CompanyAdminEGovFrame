<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="pagination" tagdir="/WEB-INF/tags/common/pagination" %>

<div style="display: flex; flex-direction: column; gap: 10px; align-items: center;">
    <div class="grayOutlineSection" style="width: 100%; align-items: center;">
        <table class="cmm-table cmm-table--fixed" style="align-self: center;">
            <colgroup>
                <col style="width: 40px;">   <%-- 선택 --%>
                <col style="width: 120px;">  <%-- 자산 번호 --%>
                <col style="width: 90px;">  <%-- 분류 --%>
                <col style="width: 160px;">  <%-- 모델명 --%>
                <col style="width: 200px;">  <%-- 현재 사용자 --%>
                <col style="width: 90px;">  <%-- 구매일 --%>
                <col style="width: 60px;">  <%-- 상태 --%>
                <col style="width: 160px;">  <%-- 관리 --%>
            </colgroup>
            <thead>
                <tr>
                    <th>선택</th>
                    <th>자산 번호</th>
                    <th>분류</th>
                    <th>모델명</th>
                    <th>현재 사용자</th>
                    <th>구매일</th>
                    <th>상태</th>
                    <th>관리</th>
                </tr>
            </thead>
            <tbody data-bind-list="assetList" data-empty-text="조회된 자산 리스트가 없습니다.">
                <template>
                    <tr class="cmm-table__row">
                        <td>
                            <div data-bind-visible="isSelectable">
                                <input:checkbox
                                    bindValues="selectedAssetIds"
                                    valueField="id"
                                    onClick="AllAssetPage.toggleSelectedAssetIds($(this).closest('tr').data('item'))" />
                            </div>
                        </td>
                        <td data-field="assetNumber"></td>
                        <td data-field="assetType"></td>
                        <td class="is-align-start" data-field="modelName"></td>
                        <td class="is-align-start" data-field="currentUser"></td>
                        <td data-field="introductionDt"></td>
                        <td data-field="assetStatus"></td>
                        <td>
                            <div style="display: flex; gap: 4px; justify-content: center;">
                                <button:outlinedButton
                                    text="수정"
                                    componentSize="SMALL"
                                    disabled="false"
                                    onClick="AllAssetPage.openModifyAssetModal($(this).closest('tr').data('item'))" />
                                <button:outlinedButton
                                    text="삭제"
                                    componentSize="SMALL"
                                    disabled="false"
                                    onClick="AllAssetPage.openDeleteAssetModal($(this).closest('tr').data('item'))" />
                            </div>
                        </td>
                    </tr>
                </template>
            </tbody>
        </table>
    </div>
    <%-- 페이지네이션 버튼 부분 --%>
    <pagination:pagination
        bindPage="assetPagination"
        onPageChange="AllAssetPage.changePage" />
</div>