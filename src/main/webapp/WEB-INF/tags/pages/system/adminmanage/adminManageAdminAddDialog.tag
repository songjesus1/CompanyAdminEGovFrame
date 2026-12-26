<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="deptGroupCode" value="<%= CommonCodeUtils.DEPARTMENT_GROUP_CODE %>" />
<c:set var="jobGroupCode" value="<%= CommonCodeUtils.JOB_GRADE_GROUP_CODE %>" />
<c:set var="authGroupCode" value="<%= CommonCodeUtils.AUTH_GROUP_GROUP_CODE %>" />

<%-- 신규 사원 등록 다이얼로그 --%>
<dialog:customDialog
    title="신규 사원 등록"
    bindOpen="isAddAdminOpen"
    onClose="AdminManagePage.closeAddAdminModal()">
    <div style="display: flex; flex-direction: column;">
        <div style="display: flex; gap: 10px; padding: 10px;">
            <%-- 사번 ~ 사용 여부 --%>
            <div style="display: flex; flex-direction: column; gap: 10px;">
                <div class="horizontalInput">
                    <text:text
                        text="사번"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="150" />
                    <input:textfield
                        componentSize="SMALL"
                        type="text"
                        value=""
                        placeholder="사번을 입력하세요"
                        maxLength="30"
                        sizeType="FIX_SIZE"
                        fixWidth="150"
                        disabled="false"
                        onInput="AdminAddModal.handleInput('userNumber', this.value)" />
                    <button:primarybutton
                        text="중복확인"
                        componentSize="SMALL"
                        bindDisabled="userNumber"
                        onClick="AdminManagePage.userNumberDuplicateCheck()" />
                </div>
                <div class="horizontalInput">
                    <text:text
                        text="이름"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="150" />
                    <input:textfield
                        componentSize="SMALL"
                        type="text"
                        value=""
                        placeholder="이름을 입력하세요"
                        maxLength="30"
                        sizeType="FIX_SIZE"
                        fixWidth="250"
                        disabled="false"
                        onInput="AdminAddModal.handleInput('name', this.value)" />
                </div>
                <div class="horizontalInput">
                    <text:text
                        text="비밀번호"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="150" />
                    <input:textfield
                        componentSize="SMALL"
                        type="password"
                        value=""
                        placeholder="비밀번호를 입력하세요"
                        maxLength="30"
                        sizeType="FIX_SIZE"
                        fixWidth="250"
                        disabled="false"
                        onInput="AdminAddModal.handleInput('password', this.value)" />
                </div>
                <div class="horizontalInput">
                    <text:text
                        text="비밀번호 확인"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="150" />
                    <input:textfield
                        componentSize="SMALL"
                        type="password"
                        value=""
                        placeholder="비밀번호를 다시 입력하세요"
                        maxLength="30"
                        sizeType="FIX_SIZE"
                        fixWidth="250"
                        disabled="false"
                        onInput="AdminAddModal.handleInput('passwordCheck', this.value)" />
                </div>
                <div class="horizontalInput">
                    <text:text
                        text="사용 여부"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="150" />
                    <input:radioButton
                        text="사용"
                        value="Y"
                        bindValue="useYn"
                        onClick="AdminAddModal.handleInput('useYn', 'Y')" />
                    <input:radioButton
                        text="미사용"
                        value="N"
                        bindValue="useYn"
                        onClick="AdminAddModal.handleInput('useYn', 'N')" />
                </div>
            </div>
            <%-- 부서 ~ 권한 그룹 --%>
            <div style="display: flex; flex-direction: column; gap: 10px; flex: 1;">
                <div class="horizontalInput">
                    <text:text
                        text="부서"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="80" />
                    <input:selector
                        placeholder="부서를 선택하세요"
                        valueField="id"
                        labelField="detailCodeName"
                        bindOptions="commonCodeList.${deptGroupCode}"
                        bindValue="departmentCodeId"
                        sizeType="FIX_SIZE"
                        fixWidth="250"
                        disabled="false"
                        onSelect="AdminAddModal.onSelectDepartment" />
                </div>
                <div class="horizontalInput">
                    <text:text
                        text="직급"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="80" />
                    <input:selector
                        placeholder="직급을 선택하세요"
                        valueField="id"
                        labelField="detailCodeName"
                        bindOptions="commonCodeList.${jobGroupCode}"
                        bindValue="jobGradeCodeId"
                        sizeType="FIX_SIZE"
                        fixWidth="250"
                        disabled="false"
                        onSelect="AdminAddModal.onSelectJobGrade" />
                </div>
                <div class="horizontalInput">
                    <text:text
                        text="권한 그룹"
                        weight="BOLD"
                        color="black"
                        textSize="16"
                        sizeType="FIX_SIZE"
                        fixWidth="80" />
                    <input:selector
                        placeholder="권한 그룹을 선택하세요"
                        valueField="id"
                        labelField="detailCodeName"
                        bindOptions="commonCodeList.${authGroupCode}"
                        bindValue="authGroupCodeId"
                        sizeType="FIX_SIZE"
                        fixWidth="250"
                        disabled="false"
                        onSelect="AdminAddModal.onSelectAuthGroup" />
                </div>
            </div>
        </div>
        <%-- 버튼 리스트 --%>
        <div class="horizontalButtonList">
            <button:outlinedButton
                text="취소"
                componentSize="MEDIUM"
                sizeType="FIX_SIZE"
                fixWidth="100"
                disabled="false"
                onClick="AdminManagePage.closeAddAdminModal()" />
            <button:primarybutton
                text="등록"
                componentSize="MEDIUM"
                sizeType="FIX_SIZE"
                fixWidth="100"
                bindDisabled="isValid"
                onClick="AdminManagePage.addAdmin()" />
        </div>
    </div>
</dialog:customDialog>