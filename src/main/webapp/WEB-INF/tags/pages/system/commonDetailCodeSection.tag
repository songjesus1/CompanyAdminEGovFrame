<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>

<div style="flex: 1; display: inline-flex; flex-direction: column; gap: 10px;">
    <%-- 제목 부분 --%>
    <div class="grayOutlineSection">
        <text:text
            text="상세코드 목록"
            weight="BOLD"
            color="black"
            textSize="16" />
    </div>
    <%-- 버튼 리스트 --%>
    <div style="display: flex; gap: 10px;">
        <button:primarybutton
            text="코드 추가"
            componentSize="MEDIUM"
            bindDisabled="selectedGroupCodeId"
            onClick="CommonCodePage.openAddDetailCodeModal()" />
        <button:primarybutton
            text="선택 항목 수정"
            componentSize="MEDIUM"
            bindDisabled="selectedDetailCodeId"
            onClick="CommonCodePage.openModifyDetailCodeModal()" />
        <button:primarybutton
            text="선택 항목 삭제"
            componentSize="MEDIUM"
            bindDisabled="selectedDetailCodeId"
            onClick="CommonCodePage.openDeleteDetailCodeModal()" />
    </div>
    <%-- 상세코드 목록 --%>
    <div class="grayOutlineSection">
        <table class="cmm-table cmm-table--fixed">
            <colgroup>
                <col style="width: 40px;">   <%-- 선택 --%>
                <col style="width: 200px;">  <%-- 상세코드 --%>
                <col style="width: 200px;">  <%-- 코드명 --%>
                <col style="width: 100px;">  <%-- 정렬순서 --%>
                <col style="width: 80px;">  <%-- 사용여부 --%>
            </colgroup>
            <thead>
                <tr>
                    <th>선택</th>
                    <th>상세코드</th>
                    <th>코드명</th>
                    <th>정렬순서</th>
                    <th>사용여부</th>
                </tr>
            </thead>
            <tbody data-bind-list="detailCodeList" data-empty-text="조회된 그룹코드 리스트가 없습니다.">
                <template>
                    <tr class="cmm-table__row">
                        <td>
                            <input:radioButton
                                bindValue="selectedDetailCodeId"
                                valueField="id"
                                onClick="CommonCodePage.selectDetailCode($(this).closest('tr').data('item'))"
                            />
                        </td>
                        <td class="is-align-start" data-field="detailCodeId"></td>
                        <td data-field="detailCodeName"></td>
                        <td data-field="sort"></td>
                        <td data-field="useYn"></td>
                    </tr>
                </template>
            </tbody>
        </table>
    </div>
</div>