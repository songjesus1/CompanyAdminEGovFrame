<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="deptGroupCode" value="<%= CommonCodeUtils.DEPARTMENT_GROUP_CODE %>" />
<c:set var="jobGroupCode" value="<%= CommonCodeUtils.JOB_GRADE_GROUP_CODE %>" />
<c:set var="authGroupCode" value="<%= CommonCodeUtils.AUTH_GROUP_GROUP_CODE %>" />
<c:set var="detailAuthGroupCode" value="<%= CommonCodeUtils.DETAIL_AUTH_GROUP_CODE %>" />

<div class="grayOutlineSection" style="flex: 1;">
    <text:text
        text="권한 상세 정보"
        weight="BOLD"
        color="black"
        textSize="16" />
    <div class="horizontalInput">
        <text:text
            text="사번"
            weight="BOLD"
            color="black"
            textSize="16"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <text:text
            text=""
            bindText="adminDetail.userNumber"
            textSize="16" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="이름"
            weight="BOLD"
            color="black"
            textSize="16"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <text:text
            text=""
            bindText="adminDetail.name"
            textSize="16" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="부서"
            weight="BOLD"
            color="black"
            textSize="16"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <input:selector
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${deptGroupCode}"
            bindValue="adminDetail.departmentCodeId"
            sizeType="FIX_SIZE"
            fixWidth="250"
            disabled="false"
            onSelect="AdminManagePage.onSelectDepartment" />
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
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${jobGroupCode}"
            bindValue="adminDetail.jobGradeCodeId"
            sizeType="FIX_SIZE"
            fixWidth="250"
            disabled="false"
            onSelect="AdminManagePage.onSelectJobGrade" />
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
            valueField="id"
            labelField="detailCodeName"
            bindOptions="commonCodeList.${authGroupCode}"
            bindValue="adminDetail.authGroupCodeId"
            sizeType="FIX_SIZE"
            fixWidth="250"
            disabled="false"
            onSelect="AdminManagePage.onSelectAuthGroup" />
    </div>
    <div class="horizontalInput">
        <text:text
            text="세부 권한"
            weight="BOLD"
            color="black"
            textSize="16"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <div data-bind-list="commonCodeList.${detailAuthGroupCode}"
             style="display: flex; flex-direction: column; gap: 10px;">
            <template>
                <input:checkbox
                    bindValues="adminDetail.detailAuthCodeIds"
                    valueField="id"
                    textField="detailCodeName"
                    onClick="AdminManagePage.toggleDetailAuth($(this).data('item'))" />
            </template>
        </div>
    </div>
    <div class="horizontalInput">
        <text:text
            text="사용 여부"
            weight="BOLD"
            color="black"
            textSize="16"
            sizeType="FIX_SIZE"
            fixWidth="80" />
        <input:radioButton
            text="사용"
            value="Y"
            bindValue="adminDetail.useYn"
            onClick="AdminManagePage.handleAdminDetailInput('useYn', 'Y')" />
        <input:radioButton
            text="미사용"
            value="N"
            bindValue="adminDetail.useYn"
            onClick="AdminManagePage.handleAdminDetailInput('useYn', 'N')" />
    </div>
    <button:primarybutton
        text="권한 저장"
        sizeType="FIX_SIZE"
        fixWidth="100"
        disabled="false"
        onClick="AdminManagePage.modifyAdmin()" />
</div>