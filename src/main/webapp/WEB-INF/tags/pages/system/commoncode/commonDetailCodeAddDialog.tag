<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<%-- 상세코드 추가 --%>
<dialog:customDialog
    title="상세코드 추가"
    bindOpen="isAddDetailCodeOpen"
    onClose="CommonCodePage.closeAddDetailCodeModal()">
    <div style="display: flex; flex-direction: column;">
        <%-- 공통상세코드 상세정보 입력 --%>
        <div style="display: flex; flex-direction: column; gap: 10px; padding: 10px;">
            <div class="horizontalInput">
                <text:text
                    text="상위 코드 그룹"
                    weight="BOLD"
                    color="black"
                    textSize="16"
                    sizeType="FIX_SIZE"
                    fixWidth="150" />
                <input:textfield
                    componentSize="SMALL"
                    type="text"
                    value=""
                    bindValue="commonGroupCodeName"
                    sizeType="FIX_SIZE"
                    fixWidth="250"
                    disabled="true" />
            </div>
            <div class="horizontalInput">
                <text:text
                    text="상세 코드 ID"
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
                    onInput="CommonDetailCodeAddModal.handleInput('detailCodeId', this.value)" />
            </div>
            <div class="horizontalInput">
                <text:text
                    text="상세 코드명"
                    weight="BOLD"
                    color="black"
                    textSize="16"
                    sizeType="FIX_SIZE"
                    fixWidth="150" />
                <input:textfield
                    componentSize="SMALL"
                    type="text"
                    value=""
                    placeholder="코드명을 입력하세요"
                    maxLength="30"
                    sizeType="FIX_SIZE"
                    fixWidth="250"
                    disabled="false"
                    onInput="CommonDetailCodeAddModal.handleInput('detailCodeName', this.value)" />
            </div>
            <div class="horizontalInput">
                <text:text
                    text="순서"
                    weight="BOLD"
                    color="black"
                    textSize="16"
                    sizeType="FIX_SIZE"
                    fixWidth="150" />
                <input:textfield
                    componentSize="SMALL"
                    type="number"
                    value=""
                    placeholder="표시 순서 입력"
                    sizeType="FIX_SIZE"
                    fixWidth="250"
                    disabled="false"
                    onInput="CommonDetailCodeAddModal.handleInput('sort', this.value)" />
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
                    onClick="CommonDetailCodeAddModal.handleInput('useYn', 'Y')" />
                <input:radioButton
                    text="미사용"
                    value="N"
                    bindValue="useYn"
                    onClick="CommonDetailCodeAddModal.handleInput('useYn', 'N')" />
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
                    placeholder="코드에 대한 설명을 입력하세요"
                    sizeType="FIX_SIZE"
                    fixWidth="250"
                    disabled="false"
                    onInput="CommonDetailCodeAddModal.handleInput('comment', this.value)" />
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
                onClick="CommonCodePage.closeAddDetailCodeModal()" />
            <button:primarybutton
                text="저장"
                componentSize="MEDIUM"
                sizeType="FIX_SIZE"
                fixWidth="100"
                bindDisabled="isValid"
                onClick="CommonCodePage.addDetailCode()" />
        </div>
    </div>
</dialog:customDialog>