<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>
<%@ taglib prefix="systemDialog" tagdir="/WEB-INF/tags/pages/system" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="공통코드 관리"
            weight="BOLD"
            color="black"
            textSize="20" />
        <div style="display: flex; gap: 10px;">
            <%-- 그룹코드 목록 --%>
            <div style="display: inline-flex; flex-direction: column; gap: 10px;">
                <%-- 검색 부분 --%>
                <div class="grayOutlineSection" style="gap: 4px;">
                    <text:text
                        text="그룹코드 목록"
                        weight="BOLD"
                        color="black"
                        textSize="16" />
                    <div style="display: inline-flex; gap: 10px;">
                        <input:textfield
                            componentSize="SMALL"
                            type="text"
                            value=""
                            placeholder="그룹코드 또는 그룹코드명 입력"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="CommonCodePage.handleInput('groupCodeKeyword', this.value)" />
                        <button:primarybutton
                            text="검색"
                            componentSize="SMALL"
                            sizeType="FIX_SIZE"
                            fixWidth="100"
                            disabled="false"
                            onClick="CommonCodePage.searchGroupCodeList()" />
                    </div>
                </div>
                <%-- 그룹 추가 버튼--%>
                <div>
                    <button:primarybutton
                        text="그룹 추가"
                        componentSize="MEDIUM"
                        sizeType="DEFAULT_SIZE"
                        disabled="false"
                        onClick="CommonCodePage.openAddGroupCodeModal()" />
                </div>
                <%-- 그룹코드 리스트 부분 --%>
                <div class="grayOutlineSection">
                    <table class="cmm-table cmm-table--fixed">
                        <colgroup>
                            <col style="width: 40px;">   <%-- 선택 --%>
                            <col style="width: 200px;">  <%-- 코드 --%>
                            <col style="width: 150px;">  <%-- 그룹코드명 --%>
                        </colgroup>
                        <thead>
                            <tr>
                                <th>선택</th>
                                <th>코드</th>
                                <th>그룹코드명</th>
                            </tr>
                        </thead>
                        <tbody data-bind-list="groupCodeList" data-empty-text="조회된 그룹코드 리스트가 없습니다.">
                            <template>
                                <tr class="cmm-table__row">
                                    <td>
                                        <input:radioButton
                                            bindValue="selectedId"
                                            valueField="id"
                                            onClick="CommonCodePage.selectGroupCode($(this).closest('tr').data('item'))"
                                        />
                                    </td>
                                    <td data-field="groupCodeId"></td>
                                    <td data-field="groupCodeName"></td>
                                </tr>
                            </template>
                        </tbody>
                    </table>
                </div>
            </div>
            <%-- 상세코드 목록 --%>
            <div style="display: inline-flex; flex-direction: column; gap: 10px;">
            </div>
        </div>
    </div>

    <%-- 공통코드 그룹 추가--%>
    <systemDialog:commonGroupCodeAddDialog/>

    <script src="/js/pages/system/commonCode.js"></script>
</cmm:layout>