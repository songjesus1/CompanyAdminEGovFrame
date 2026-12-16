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
    </div>
</dialog:customDialog>