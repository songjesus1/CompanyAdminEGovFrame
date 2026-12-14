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

<%-- 기본값 처리 --%>

<c:set var="cpnSize"
       value="${empty componentSize ? 'medium' : componentSize.size}" />

<%-- Enum 메서드로 width 계산 (기본값은 DEFAULT_SIZE) --%>
<c:set var="computedWidth" value="${empty sizeType ? '' : sizeType.getComponentWidth(fixWidth)}" />

<div class="btn-primary btn-primary--${cpnSize} ${disabled or not empty bindDisabled ? 'is-disabled' : ''}"
     <c:if test="${not empty bindDisabled}">data-bind-disabled="${bindDisabled}"</c:if>
     <c:if test="${not empty computedWidth}">style="width: ${computedWidth};"</c:if>
     <c:if test="${not empty onClick and not disabled}">onclick="${onClick}"</c:if>
     <c:if test="${disabled or not empty bindDisabled}">aria-disabled="true"</c:if>>

    <c:if test="${not empty leftIcon}">
        <img src="${leftIcon}" alt="" class="btn-primary__icon" />
    </c:if>

    <text:text text="${text}" weight="MEDIUM" color="--color-white" />

    <c:if test="${not empty rightIcon}">
        <img src="${rightIcon}" alt="" class="btn-primary__icon" />
    </c:if>
</div>