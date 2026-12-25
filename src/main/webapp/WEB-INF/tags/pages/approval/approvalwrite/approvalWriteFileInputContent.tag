<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="file" tagdir="/WEB-INF/tags/common/file" %>

<div class="grayOutlineSection">
    <div class="horizontalInput">
        <text:text
            text="첨부 파일"
            weight="BOLD"
            textSize="20" />
        <button:primarybutton
            text="파일 업로드"
            componentSize="SMALL"
            leftIcon="/images/file_upload.png"
            disabled="false"
            onClick="$('#attachFileInput').click();" />
        <input type="file"
           id="attachFileInput"
           style="display: none;"
           onchange="ApprovalWritePage.handleFileChange(this)" />
    </div>
    <file:fileUploadItem
        bindFile="selectedFile"
        onRemove="ApprovalWritePage.removeFile()" />
</div>