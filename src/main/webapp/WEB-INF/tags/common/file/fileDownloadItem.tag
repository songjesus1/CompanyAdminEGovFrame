<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ attribute name="fileName" required="false" %>
<%@ attribute name="fileSize" required="false" %>
<%@ attribute name="bindFile" required="false" %>      <%-- 단일 파일 객체 state 키 --%>
<%@ attribute name="nameField" required="false" %>     <%-- 기본: originalFileName --%>
<%@ attribute name="sizeField" required="false" %>     <%-- 기본: fileSize --%>
<%@ attribute name="urlField" required="false" %>      <%-- 기본: fileUrl --%>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="onClick" required="false" %>

<c:set var="computedWidth" value="${empty sizeType ? '100%' : sizeType.getComponentWidth(fixWidth)}" />
<c:set var="resolvedNameField" value="${empty nameField ? 'fileName' : nameField}" />
<c:set var="resolvedSizeField" value="${empty sizeField ? 'fileSize' : sizeField}" />
<c:set var="resolvedUrlField" value="${empty urlField ? 'fileDownloadUrl' : urlField}" />

<div class="cmm-file-download"
     style="width: ${computedWidth};"
     <c:if test="${not empty bindFile}">data-bind-file="${bindFile}"</c:if>
     data-name-field="${resolvedNameField}"
     data-size-field="${resolvedSizeField}"
     data-url-field="${resolvedUrlField}"
     <c:if test="${not empty onClick}">onclick="${onClick}"</c:if>>

    <div class="cmm-file-download__info">
        <span class="cmm-file-download__name" data-field="${resolvedNameField}">${fileName}</span>
        <span class="cmm-file-download__size" data-field="${resolvedSizeField}" data-format="fileSize"><c:if test="${not empty fileSize}">[${fileSize}]</c:if></span>
    </div>

    <img src="/images/download.png" alt="다운로드" class="cmm-file-download__icon" />
</div>
