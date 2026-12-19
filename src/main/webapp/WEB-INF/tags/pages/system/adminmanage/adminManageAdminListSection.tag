<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="pagination" tagdir="/WEB-INF/tags/common/pagination" %>

<div style="display: flex; flex-direction: column; gap: 10px; align-items: center; width: fit-content;">
    <%-- 검색 및 신규 사원 추가 부분 --%>
    <div class="grayOutlineSection" style="width: 100%;">
        <text:text
            text="사번/이름"
            weight="BOLD"
            color="black"
            textSize="16" />
        <div style="display: inline-flex; gap: 10px;">
            <input:textfield
                componentSize="SMALL"
                type="text"
                value=""
                placeholder="사번 또는 이름 입력"
                sizeType="FIX_SIZE"
                fixWidth="200"
                disabled="false"
                onInput="AdminManagePage.handleInput('adminKeyword', this.value)" />
            <button:primarybutton
                text="검색"
                componentSize="SMALL"
                sizeType="FIX_SIZE"
                fixWidth="100"
                disabled="false"
                onClick="AdminManagePage.searchAdminList()" />
            <button:primarybutton
                text="신규 사원 추가"
                componentSize="SMALL"
                sizeType="FIX_SIZE"
                fixWidth="150"
                disabled="false"
                onClick="AdminManagePage.openAddAdminModal()" />
        </div>
    </div>
    <%-- 사원 리스트 부분 --%>
    <div class="grayOutlineSection">
        <table class="cmm-table cmm-table--fixed">
            <colgroup>
                <col style="width: 40px;">   <%-- 선택 --%>
                <col style="width: 80px;">  <%-- 사번 --%>
                <col style="width: 70px;">  <%-- 이름 --%>
                <col style="width: 120px;">  <%-- 부서 --%>
                <col style="width: 70px;">  <%-- 직급 --%>
                <col style="width: 120px;">  <%-- 권한 그룹 --%>
            </colgroup>
            <thead>
                <tr>
                    <th>선택</th>
                    <th>사번</th>
                    <th>이름</th>
                    <th>부서</th>
                    <th>직급</th>
                    <th>권한 그룹</th>
                </tr>
            </thead>
            <tbody data-bind-list="adminList" data-empty-text="조회된 사원 리스트가 없습니다.">
                <template>
                    <tr class="cmm-table__row">
                        <td>
                            <input:radioButton
                                bindValue="selectedAdminId"
                                valueField="id"
                                onClick="AdminManagePage.selectAdmin($(this).closest('tr').data('item'))"
                            />
                        </td>
                        <td data-field="userNumber"></td>
                        <td data-field="name"></td>
                        <td data-field="department"></td>
                        <td data-field="jobGrade"></td>
                        <td data-field="authGroup"></td>
                    </tr>
                </template>
            </tbody>
        </table>
    </div>
    <%-- 페이지네이션 버튼 부분 --%>
    <pagination:pagination
        bindPage="adminPagination"
        onPageChange="AdminManagePage.changePage" />
</div>