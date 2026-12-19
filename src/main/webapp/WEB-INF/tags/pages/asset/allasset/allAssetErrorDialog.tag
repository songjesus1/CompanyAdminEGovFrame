<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<dialog:customDialog
    title="에러 발생"
    bindOpen="errorModalText"
    onClose="AllAssetPage.closeErrorModal()">
    <div style="display: flex; flex-direction: column; gap: 10px; padding: 10px;">
        <%-- 오류 메시지가 자동으로 바인딩되는 영역 --%>
        <p data-bind-text="errorModalText" style="width: 100%; text-align: center; font-size: 14px; color: var(--color-black);"></p>

        <div class="horizontalButtonList">
            <button:primarybutton
                text="확인"
                sizeType="FIX_SIZE"
                fixWidth="100"
                onClick="AllAssetPage.closeErrorModal()" />
        </div>
    </div>
</dialog:customDialog>