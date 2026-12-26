<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="pagination" tagdir="/WEB-INF/tags/common/pagination" %>

<div style="display: flex; flex-direction: column; gap: 10px; align-items: center;">
    <div style="display: flex; gap: 10px; width: 100%; justify-content: start;">
        <button:primarybutton
            text="반납 신청"
            componentSize="SMALL"
            bindDisabled="selectedAssetId"
            onClick="MyAssetPage.goToReturnWrite()" />
        <button:primarybutton
            text="수리 신청"
            componentSize="SMALL"
            bindDisabled="selectedAssetId"
            onClick="MyAssetPage.goToRepairWrite()" />
    </div>

    <div class="grayOutlineSection" style="width: 100%; align-items: start;">
        <table class="cmm-table cmm-table--fixed">
            <colgroup>
                <col style="width: 40px;">   <%-- 선택 --%>
                <col style="width: 120px;">  <%-- 자산 번호 --%>
                <col style="width: 90px;">  <%-- 분류 --%>
                <col style="width: 200px;">  <%-- 모델명 --%>
                <col style="width: 90px;">  <%-- 지급일 --%>
                <col style="width: 60px;">  <%-- 상태 --%>
                <col style="width: 200px;">  <%-- 비고 --%>
            </colgroup>
            <thead>
                <tr>
                    <th>선택</th>
                    <th>자산 번호</th>
                    <th>분류</th>
                    <th>모델명</th>
                    <th>지급일</th>
                    <th>상태</th>
                    <th>비고</th>
                </tr>
            </thead>
            <tbody data-bind-list="assetList" data-empty-text="조회된 자산 리스트가 없습니다.">
                <template>
                    <tr class="cmm-table__row">
                        <td>
                            <input:radioButton
                                bindValue="selectedAssetId"
                                valueField="id"
                                onClick="MyAssetPage.selectAsset($(this).closest('tr').data('item'))"
                            />
                        </td>
                        <td data-field="assetNumber"></td>
                        <td data-field="assetType"></td>
                        <td class="is-align-start" data-field="modelName"></td>
                        <td data-field="approvalDt"></td>
                        <td data-field="status"></td>
                        <td class="is-ellipsis" data-field="comment"></td>
                    </tr>
                </template>
            </tbody>
        </table>
    </div>
    <%-- 페이지네이션 버튼 부분 --%>
    <pagination:pagination
        bindPage="assetPagination"
        onPageChange="MyAssetPage.changePage" />
</div>