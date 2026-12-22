<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="pagination" tagdir="/WEB-INF/tags/common/pagination" %>

<div style="display: flex; flex-direction: column; gap: 10px; align-items: center;">
    <div class="grayOutlineSection" style="width: 100%; align-items: center;">
        <table class="cmm-table cmm-table--fixed" style="align-self: center;">
            <colgroup>
                <col style="width: 120px;">   <%-- 문서 번호 --%>
                <col style="width: 50px;">  <%-- 구분 --%>
                <col style="width: 200px;">  <%-- 제목 --%>
                <col style="width: 100px;">  <%-- 기안자 --%>
                <col style="width: 90px;">  <%-- 기안일 --%>
                <col style="width: 90px;">  <%-- 완료일 --%>
                <col style="width: 70px;">  <%-- 현재 상태 --%>
            </colgroup>
            <thead>
                <tr>
                    <th>문서 번호</th>
                    <th>구분</th>
                    <th>제목</th>
                    <th>기안자</th>
                    <th>기안일</th>
                    <th>완료일</th>
                    <th>현재 상태</th>
                </tr>
            </thead>
            <tbody data-bind-list="approvalHistoryList" data-empty-text="조회된 기안 리스트가 없습니다.">
                <template>
                    <tr class="cmm-table__row">
                        <td data-field="docNumber"></td>
                        <td data-field="approvalType"></td>
                        <td class="is-align-start" data-field="title"></td>
                        <td data-field="proposalAdminUserName"></td>
                        <td data-field="proposalCreatedAt"></td>
                        <td data-field="approvalDt" data-default="-"></td>
                        <td data-field="approvalStatus"></td>
                    </tr>
                </template>
            </tbody>
        </table>
    </div>
    <%-- 페이지네이션 버튼 부분 --%>
    <pagination:pagination
        bindPage="approvalPagination"
        onPageChange="AllAssetPage.changePage" />
</div>