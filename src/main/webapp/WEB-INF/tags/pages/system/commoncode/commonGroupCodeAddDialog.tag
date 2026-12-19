<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<%-- 공통코드 그룹 추가--%>
<dialog:customDialog
    title="공통코드 그룹 추가"
    bindOpen="isAddGroupCodeOpen"
    onClose="CommonCodePage.closeAddGroupCodeModal()">
    <div style="display: flex; flex-direction: column;">
        <%-- 공통코드 그룹 상세정보 입력 --%>
        <div style="display: flex; flex-direction: column; gap: 10px; padding: 10px;">
            <div class="horizontalInput">
                <text:text
                    text="그룹 코드 ID"
                    weight="BOLD"
                    color="black"
                    textSize="16"
                    sizeType="FIX_SIZE"
                    fixWidth="150" />
                <input:textfield
                    componentSize="SMALL"
                    type="text"
                    value=""
                    placeholder="영문 대문자/숫자 조합 입력"
                    maxLength="30"
                    sizeType="FIX_SIZE"
                    fixWidth="250"
                    disabled="false"
                    onInput="CommonGroupCodeModal.handleInput('groupCodeId', this.value)" />
            </div>
            <div class="horizontalInput">
                <text:text
                    text="그룹 코드명"
                    weight="BOLD"
                    color="black"
                    textSize="16"
                    sizeType="FIX_SIZE"
                    fixWidth="150" />
                <input:textfield
                    componentSize="SMALL"
                    type="text"
                    value=""
                    placeholder="그룹 코드명을 입력하세요"
                    maxLength="30"
                    sizeType="FIX_SIZE"
                    fixWidth="250"
                    disabled="false"
                    onInput="CommonGroupCodeModal.handleInput('groupCodeName', this.value)" />
            </div>
            <div class="horizontalInput">
                <text:text
                    text="설명"
                    weight="BOLD"
                    color="black"
                    textSize="16"
                    sizeType="FIX_SIZE"
                    fixWidth="150" />
                <input:textBox
                    value=""
                    placeholder="그룹 코드에 대한 설명을 입력하세요"
                    sizeType="FIX_SIZE"
                    fixWidth="250"
                    disabled="false"
                    onInput="CommonGroupCodeModal.handleInput('comment', this.value)" />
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
                onClick="CommonCodePage.closeAddGroupCodeModal()" />
            <button:primarybutton
                text="저장"
                componentSize="MEDIUM"
                sizeType="FIX_SIZE"
                fixWidth="100"
                bindDisabled="isValid"
                onClick="CommonCodePage.addGroupCode()" />
        </div>
    </div>
</dialog:customDialog>