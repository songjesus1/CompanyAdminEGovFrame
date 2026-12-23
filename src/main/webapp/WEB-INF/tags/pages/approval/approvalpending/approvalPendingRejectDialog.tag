<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<dialog:customDialog
        title="결재 대기 반려 확인"
        bindOpen="isRejectModalOpen"
        onClose="ApprovalPendingPage.closeRejectModal()">
        <div style="display: flex; flex-direction: column; align-items: center; gap: 10px; padding: 10px;">
            <text:text
                text="체크한 문서들의 결재 상태를 반려하시겠습니까?"
                color="black"
                textSize="16" />
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="취소"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalPendingPage.closeRejectModal()" />
                <button:outlinedButton
                    text="반려"
                    borderColor="red"
                    textColor="red"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalPendingPage.rejectPendingDocForList()" />
            </div>
        </div>
</dialog:customDialog>