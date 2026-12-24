<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- Props 정의 --%>
<%@ attribute name="fileName" required="false" %>      <%-- 정적 파일명 (예: 견적서_노트북.pdf) --%>
<%@ attribute name="fileSize" required="false" %>      <%-- 정적 파일 용량 (예: 1.2 MB) --%>
<%@ attribute name="bindFile" required="false" %>      <%-- 단일 파일 객체 state 키 --%>
<%@ attribute name="nameField" required="false" %>     <%-- 파일명 필드 (기본: name - JS File 객체와 호환) --%>
<%@ attribute name="sizeField" required="false" %>     <%-- 용량 필드 (기본: size - JS File 객체와 호환) --%>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="onRemove" required="false" %>      <%-- 우측 X 버튼 클릭 시 실행할 삭제 핸들러 --%>

<%-- 기본값 처리 (브라우저 input[type=file]의 File 객체 속성명인 name, size를 기본값으로 설정) --%>
<c:set var="computedWidth" value="${empty sizeType ? '100%' : sizeType.getComponentWidth(fixWidth)}" />
<c:set var="resolvedNameField" value="${empty nameField ? 'name' : nameField}" />
<c:set var="resolvedSizeField" value="${empty sizeField ? 'size' : sizeField}" />

<div class="cmm-file-item"
     style="width: ${computedWidth};"
     <c:if test="${not empty bindFile}">data-bind-file="${bindFile}"</c:if>
     data-name-field="${resolvedNameField}"
     data-size-field="${resolvedSizeField}">

    <div class="cmm-file-item__info">
        <span class="cmm-file-item__name" data-field="${resolvedNameField}">${fileName}</span>
        <span class="cmm-file-item__size"
              data-field="${resolvedSizeField}"
              data-format="fileSize"><c:if test="${not empty fileSize}">[${fileSize}]</c:if></span>
    </div>

    <%-- 우측 삭제(X) 버튼 (클릭 시 파일 제거 핸들러 실행) --%>
    <button type="button"
            class="cmm-file-item__remove"
            aria-label="첨부파일 삭제"
            <c:if test="${not empty onRemove}">onclick="${onRemove}"</c:if>>
        <img src="/images/close.png" alt="삭제" class="cmm-file-item__icon" />
    </button>
</div>