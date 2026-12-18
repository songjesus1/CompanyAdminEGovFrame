<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- Props 정의 --%>
<%@ attribute name="isChecked" required="false" type="java.lang.Boolean" %> <%-- 초기 정적 체크 여부 --%>
<%@ attribute name="bindChecked" required="false" %> <%-- 단일 Boolean state 키 (예: isAllChecked) --%>
<%@ attribute name="bindValues" required="false" %>  <%-- 다중 선택 배열(Array) state 키 (예: selectedIds) --%>
<%@ attribute name="value" required="false" %>       <%-- 배열에 포함될 정적 고유 값 --%>
<%@ attribute name="valueField" required="false" %>  <%-- data-bind-list 내부에서 item의 값을 추출할 필드명 --%>
<%@ attribute name="text" required="false" %>        <%-- 우측 라벨 텍스트 --%>
<%@ attribute name="textField" required="false" %>   <%-- data-bind-list 내부에서 라벨을 추출할 필드명 --%>
<%@ attribute name="onClick" required="false" %>     <%-- 클릭 시 실행할 JS 핸들러 --%>

<c:set var="checkedState" value="${not empty isChecked and isChecked}" />
<c:set var="onImg" value="/images/check_choice.png" />
<c:set var="offImg" value="/images/check_empty.png" />

<div class="horizontalCheck ${checkedState ? 'is-checked' : ''}"
     data-on-src="${onImg}"
     data-off-src="${offImg}"
     <c:if test="${not empty bindChecked}">data-bind-checked="${bindChecked}"</c:if>
     <c:if test="${not empty bindValues}">data-bind-checkbox-list="${bindValues}"</c:if>
     <c:if test="${not empty value}">data-checkbox-value="${value}"</c:if>
     <c:if test="${not empty valueField}">data-value-field="${valueField}"</c:if>
     <c:if test="${not empty textField}">data-text-field="${textField}"</c:if>
     <c:if test="${not empty onClick}">onclick="${onClick}"</c:if>>

    <img src="${checkedState ? onImg : offImg}" alt="" class="checkIcon" />

    <c:if test="${not empty text or not empty textField}">
        <text:text text="${text}" />
    </c:if>
</div>
