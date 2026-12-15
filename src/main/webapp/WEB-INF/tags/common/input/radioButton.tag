<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- Props 정의 --%>
<%@ attribute name="isChecked" required="false" type="java.lang.Boolean" %>
<%@ attribute name="bindChecked" required="false" %> <%-- 바인딩할 JS 상태 변수명 (예: isValid) --%>
<%@ attribute name="bindValue" required="false" %>   <%-- 비교할 문자열 state 키 (예: selectedGroupCodeId) --%>
<%@ attribute name="valueField" required="false" %>
<%@ attribute name="value" required="false" %>
<%@ attribute name="text" required="false" %>
<%@ attribute name="onClick" required="false" %>

<c:set var="checkedState" value="${not empty isChecked and isChecked}" />
<c:set var="onImg" value="/images/radio_choice.png" />
<c:set var="offImg" value="/images/radio_empty.png" />

<div class="horizontalCheck ${checkedState ? 'is-checked' : ''}"
    data-on-src="${onImg}"
    data-off-src="${offImg}"
    <c:if test="${not empty bindChecked}">data-bind-checked="${bindChecked}"</c:if>
    <c:if test="${not empty bindValue}">data-bind-radio="${bindValue}"</c:if>
    <c:if test="${not empty value}">data-radio-value="${value}"</c:if>
    <c:if test="${not empty valueField}">data-value-field="${valueField}"</c:if>
    <c:if test="${not empty onClick}">onclick="${onClick}"</c:if>>

    <img src="${checkedState ? onImg : offImg}" alt="" class="checkIcon" />

    <c:if test="${not empty text}">
        <text:text text="${text}" />
    </c:if>
</div>