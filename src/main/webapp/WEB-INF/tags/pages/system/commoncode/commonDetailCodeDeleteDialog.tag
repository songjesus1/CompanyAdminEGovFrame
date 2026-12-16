<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<dialog:customDialog
        title="상세코드 삭제 확인"
        bindOpen="isDeleteDetailCodeOpen"
        onClose="CommonCodePage.closeDeleteDetailCodeModal()">
        <div style="display: flex; flex-direction: column; align-items: center; gap: 10px; padding: 10px;">
            <text:text
                text="삭제하시겠습니까?"
                color="black"
                textSize="16" />
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="취소"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="CommonCodePage.closeDeleteDetailCodeModal()" />
                <button:outlinedButton
                    text="삭제"
                    borderColor="red"
                    textColor="red"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="CommonCodePage.deleteDetailCode()" />
            </div>
        </div>
    </dialog:customDialog>