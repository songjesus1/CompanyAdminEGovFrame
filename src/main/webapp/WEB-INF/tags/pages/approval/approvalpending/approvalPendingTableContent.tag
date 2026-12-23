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
                <col style="width: 120px;">  <%-- 문서 번호 --%>
                <col style="width: 200px;">  <%-- 제목 --%>
                <col style="width: 120px;">  <%-- 기안자 --%>
                <col style="width: 90px;">  <%-- 기안일 --%>
            </colgroup>
            <thead>
                <tr>
                    <th>선택</th>
                    <th>문서 번호</th>
                    <th>제목</th>
                    <th>기안자</th>
                    <th>기안일</th>
                </tr>
            </thead>
            <tbody data-bind-list="approvalPendingList" data-empty-text="조회된 결재 대기함 리스트가 없습니다.">
                <template>
                    <tr class="cmm-table__row">
                        <td>
                            <input:checkbox
                                bindValues="selectedPendingIds"
                                valueField="id"
                                onClick="ApprovalPendingPage.toggleSelectedPendingIds($(this).closest('tr').data('item'))" />
                        </td>
                        <td data-field="docNumber"></td>
                        <td class="is-align-start"
                            data-field="title"
                                style="color: var(--color-blue); text-decoration: underline; cursor: pointer;"
                                onclick="ApprovalPendingPage.openApprovalPendingDetailModal($(this).closest('tr').data('item'))">
                        </td>
                        <td data-field="proposalAdmin"></td>
                        <td data-field="createdAt"></td>
                    </tr>
                </template>
            </tbody>
        </table>
    </div>
    <%-- 페이지네이션 버튼 부분 --%>
    <pagination:pagination
        bindPage="pagination"
        onPageChange="ApprovalPendingPage.changePage" />
</div>