<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- Props 정의 --%>
<%@ attribute name="value" required="false" %>
<%@ attribute name="bindValue" required="false" %>
<%@ attribute name="placeholder" required="false" %>
<%@ attribute name="disabled" required="false" type="java.lang.Boolean" %>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="onInput" required="false" %>   <%-- 타이핑할 때마다 실시간 실행 --%>

<%-- Enum 메서드로 width 계산 (기본값은 DEFAULT_SIZE) --%>
<c:set var="computedWidth" value="${empty sizeType ? '' : sizeType.getComponentWidth(fixWidth)}" />

<div class="text-box-border ${disabled ? 'is-disabled' : ''}"
    <c:if test="${not empty computedWidth}">style="width: ${computedWidth};"</c:if>>
    <textarea
        <c:if test="${not empty bindValue}">data-bind-value="${bindValue}"</c:if>
        <c:if test="${not empty placeholder}">placeholder="${placeholder}"</c:if>
        <c:if test="${not empty onInput}">oninput="${onInput}"</c:if>
        class="text-box-input"
        <c:if test="${disabled}">disabled="disabled"</c:if>
    ><c:out value="${value}" /></textarea>
</div>