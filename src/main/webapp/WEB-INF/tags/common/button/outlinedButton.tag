<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%-- Props 정의 --%>
<%@ attribute name="text" required="true" %>
<%@ attribute
    name="componentSize"
    required="false"
    type="com.example.companyadmin.global.enums.ComponentSize" %>  <%-- 'MEDIUM'(기본값), 'SMALL' --%>
<%@ attribute name="leftIcon" required="false" %>  <%-- 아이콘 이미지 경로 (예: /images/icons/eye.svg) --%>
<%@ attribute name="rightIcon" required="false" %>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="disabled" required="false" type="java.lang.Boolean" %>
<%@ attribute name="onClick" required="false" %>
<%@ attribute name="bindDisabled" required="false" %> <%-- 바인딩할 JS 상태 변수명 (예: isValid) --%>
<%@ attribute name="borderColor" required="false" %>   <%-- '--color-gray' 또는 'gray' 등 --%>
<%@ attribute name="textColor" required="false" %>   <%-- '--color-black' 또는 'gray' 등 --%>

<%-- 기본값 처리 --%>

<c:set var="cpnSize"
       value="${empty componentSize ? 'medium' : componentSize.size}" />

<%-- Enum 메서드로 width 계산 (기본값은 DEFAULT_SIZE) --%>
<c:set var="computedWidth" value="${empty sizeType ? '' : sizeType.getComponentWidth(fixWidth)}" />

<%-- 경계선 색상 처리 --%>
<c:set var="resolvedBorderColor" value="${empty borderColor ? 'var(--color-gray)' : (borderColor.startsWith('--') ? 'var('.concat(borderColor).concat(')') : borderColor)}" />
<%-- 경계선 색상 처리 --%>
<c:set var="resolvedTextColor" value="${empty textColor ? 'var(--color-black)' : (textColor.startsWith('--') ? 'var('.concat(textColor).concat(')') : textColor)}" />

<div class="btn-outlined btn-outlined--${cpnSize} ${disabled or not empty bindDisabled ? 'is-disabled' : ''}"
     style="width: ${computedWidth}; border: 1px solid ${resolvedBorderColor}"
     <c:if test="${not empty bindDisabled}">data-bind-disabled="${bindDisabled}"</c:if>
     <c:if test="${not empty onClick and not disabled}">onclick="${onClick}"</c:if>
     <c:if test="${disabled or not empty bindDisabled}">aria-disabled="true"</c:if>>

    <c:if test="${not empty leftIcon}">
        <img src="${leftIcon}" alt="" class="btn-outlined__icon" />
    </c:if>

    <text:text text="${text}" weight="MEDIUM" color="${resolvedTextColor}" />

    <c:if test="${not empty rightIcon}">
        <img src="${rightIcon}" alt="" class="btn-outlined__icon" />
    </c:if>
</div>