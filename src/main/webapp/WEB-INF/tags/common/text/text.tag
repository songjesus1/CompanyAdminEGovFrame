<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- Props 정의 --%>
<%@ attribute name="text" required="true" %>
<%@ attribute name="bindText" required="false" %>
<%@ attribute
    name="weight"
    required="false"
    type="com.example.companyadmin.global.enums.FontWeight" %>  <%-- 'REGULAR'(기본값), 'MEDIUM', 'BOLD' --%>
<%@ attribute name="color" required="false" %>   <%-- '--color-black' 또는 'black' 등 --%>
<%@ attribute name="textSize" required="false" %> <%-- '14'(기본값) --%>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="isUnderLine" required="false" type="java.lang.Boolean" %>
<%@ attribute name="onClick" required="false" %>

<%-- 폰트 사이즈 결정 --%>
<c:set var="fontSize" value="${empty textSize ? '14' : textSize}" />

<%-- 폰트 굵기(접미사) 결정 (기본값: Regular) --%>
<c:set var="resolvedFont"
       value="${empty weight ? 'NotoSansKR-Regular' : weight.fontFamily}" />

<%-- Enum 메서드로 width 계산 (기본값은 DEFAULT_SIZE) --%>
<c:set var="computedWidth" value="${empty sizeType ? '' : sizeType.getComponentWidth(fixWidth)}" />

<%-- 색상 처리 --%>
<c:set var="resolvedColor" value="${empty color ? 'var(--color-black)' : (color.startsWith('--') ? 'var('.concat(color).concat(')') : color)}" />

<div
    <c:if test="${isUnderLine}">class="underline"</c:if>
    <c:if test="${not empty onClick}">onclick="${onClick}"</c:if>
    style="font-family: '${resolvedFont}', sans-serif; font-size: ${fontSize}px; color: ${resolvedColor}; width: ${computedWidth}; ${onClick ? 'cursor: pointer;' : ''}"
    <c:if test="${not empty bindText}">data-bind-text="${bindText}"</c:if>>
    ${text}
</div>