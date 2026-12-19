<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<dialog:customDialog
        title="자산 상태 변경 확인"
        bindOpen="isUpdateStatusOpen"
        onClose="AllAssetPage.closeUpdateStatusModal()">
        <div style="display: flex; flex-direction: column; align-items: center; gap: 10px; padding: 10px;">
            <text:text
                text="선택 항목들의 상태를 정말 변경하시겠습니까?"
                color="black"
                textSize="16" />
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="취소"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="AllAssetPage.closeUpdateStatusModal()" />
                <button:primarybutton
                    text="확인"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="AllAssetPage.updateAssetStatus()" />
            </div>
        </div>
</dialog:customDialog>