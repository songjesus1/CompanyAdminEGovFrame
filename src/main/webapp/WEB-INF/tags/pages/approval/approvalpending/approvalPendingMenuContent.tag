<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>

<div style="display: flex; gap: 10px;">
    <button:outlinedButton
        text="반려"
        bindDisabled="isMenuButtonDisable"
        onClick="ApprovalPendingPage.openRejectModal()" />
    <button:primarybutton
        text="승인"
        bindDisabled="isMenuButtonDisable"
        onClick="ApprovalPendingPage.openApprovalModal()" />
</div>