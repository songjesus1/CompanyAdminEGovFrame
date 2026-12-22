<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- Props 정의 --%>
<%@ attribute name="title" required="false" %>
<%@ attribute name="type" required="false" %>   <%-- text(기본값), password, number 등 --%>
<%@ attribute name="value" required="false" %>
<%@ attribute name="bindValue" required="false" %>
<%@ attribute name="placeholder" required="false" %>
<%@ attribute name="disabled" required="false" type="java.lang.Boolean" %>
<%@ attribute name="leftIcon" required="false" %>       <%-- 왼쪽 아이콘 경로 --%>
<%@ attribute name="rightIcon" required="false" %>      <%-- 오른쪽 아이콘 경로 --%>
<%@ attribute name="onRightIconClick" required="false" %> <%-- 오른쪽 아이콘 클릭 이벤트 (비밀번호 토글 등) --%>
<%@ attribute
    name="componentSize"
    required="false"
    type="com.example.companyadmin.global.enums.ComponentSize" %>  <%-- 'MEDIUM'(기본값), 'SMALL' --%>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="onInput" required="false" %>   <%-- 타이핑할 때마다 실시간 실행 --%>
<%@ attribute name="maxLength" required="false" %>
<%@ attribute name="bindError" required="false" %>
<%@ attribute name="errorText" required="false" %>

<%-- 기본값 처리 --%>
<c:set var="cpnSize"
       value="${empty componentSize ? 'medium' : componentSize.size}" />

<c:set var="textFieldMaxLength" value="${empty maxLength ? '300' : maxLength}" />

<%-- Enum 메서드로 width 계산 (기본값은 DEFAULT_SIZE) --%>
<c:set var="computedWidth" value="${empty sizeType ? '' : sizeType.getComponentWidth(fixWidth)}" />

<div class="text-field"
    <c:if test="${not empty computedWidth}">style="width: ${computedWidth};"</c:if>
    >
    <c:if test="${not empty title}">
        <text:text text="${title}" weight="MEDIUM" textSize="12" />
    </c:if>
    <div class="text-field-border text-field--${cpnSize} ${disabled ? 'is-disabled' : ''}">
        <c:if test="${not empty leftIcon}">
            <img src="${leftIcon}" alt="" class="btn-primary__icon" />
        </c:if>
        <input type="${empty type ? 'text' : type}"
            maxlength="${textFieldMaxLength}"
           <c:if test="${not empty value}">value="${value}"</c:if>
           <c:if test="${not empty bindValue}">data-bind-value="${bindValue}"</c:if>
           <c:if test="${not empty placeholder}">placeholder="${placeholder}"</c:if>
           <c:if test="${not empty onInput}">oninput="${onInput}"</c:if>
           class="text-field-input"
           <c:if test="${disabled}">disabled="disabled"</c:if>
        />
        <c:if test="${not empty rightIcon}">
            <img src="${rightIcon}" alt="" class="btn-primary__icon ${not empty onRightIconClick ? 'is-clickable' : ''}"
                <c:if test="${not empty onRightIconClick}">onclick="${onRightIconClick}"</c:if> />
        </c:if>
    </div>
    <c:if test="${not empty bindError and not empty errorText}">
        <div data-bind-visible="${bindError}" style="display: none;">
            <text:text text="${errorText}" textSize="12" color="red" />
        </div>
    </c:if>
</div>