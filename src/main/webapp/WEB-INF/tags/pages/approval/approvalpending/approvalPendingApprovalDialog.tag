<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<dialog:customDialog
        title="결재 대기 승인 확인"
        bindOpen="isApprovalModalOpen"
        onClose="ApprovalPendingPage.closeApprovalModal()">
        <div style="display: flex; flex-direction: column; align-items: center; gap: 10px; padding: 10px;">
            <text:text
                text="체크한 문서들의 결재 상태를 승인하시겠습니까?"
                color="black"
                textSize="16" />
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="취소"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalPendingPage.closeApprovalModal()" />
                <button:primarybutton
                    text="승인"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalPendingPage.approvalPendingDocForList()" />
            </div>
        </div>
</dialog:customDialog>