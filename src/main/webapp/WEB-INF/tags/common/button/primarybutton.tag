<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%-- Props 정의 --%>
<%@ attribute name="text" required="true" %>
<%@ attribute
    name="buttonSize"
    required="false"
    type="com.example.companyadmin.global.enums.ButtonSize" %>  <%-- 'MEDIUM'(기본값), 'SMALL' --%>
<%@ attribute name="leftIcon" required="false" %>  <%-- 아이콘 이미지 경로 (예: /images/icons/eye.svg) --%>
<%@ attribute name="rightIcon" required="false" %>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="disabled" required="false" type="java.lang.Boolean" %>
<%@ attribute name="onClick" required="false" %>

<%-- 기본값 처리 --%>

<c:set var="btnSize"
       value="${empty buttonSize ? 'medium' : buttonSize.size}" />

<%-- Enum 메서드로 width 계산 (기본값은 DEFAULT_SIZE) --%>
<c:set var="computedWidth" value="${empty sizeType ? '' : sizeType.getComponentWidth(fixWidth)}" />

<div class="btn-primary btn-primary--${btnSize} ${disabled ? 'is-disabled' : ''}"
     <c:if test="${not empty computedWidth}">style="width: ${computedWidth};"</c:if>
     <c:if test="${not empty onClick and not disabled}">onclick="${onClick}"</c:if>
     <c:if test="${disabled}">aria-disabled="true"</c:if>>

    <c:if test="${not empty leftIcon}">
        <img src="${leftIcon}" alt="" class="btn-primary__icon" />
    </c:if>

    <text:text text="${text}" weight="MEDIUM" color="--color-white" />

    <c:if test="${not empty rightIcon}">
        <img src="${rightIcon}" alt="" class="btn-primary__icon" />
    </c:if>
</div>