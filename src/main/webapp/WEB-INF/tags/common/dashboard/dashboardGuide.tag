<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%-- Props 정의 --%>
<%@ attribute name="title" required="false" %>
<%@ attribute name="backgroundColor" required="false" %>
<%@ attribute name="icon" required="false" %>
<%@ attribute name="bindValue" required="false" %>
<%@ attribute name="value" required="false" %>

<%-- 색상 처리 --%>
<c:set var="resolvedColor" value="${empty backgroundColor ? 'var(--color-black)' : (backgroundColor.startsWith('--') ? 'var('.concat(backgroundColor).concat(')') : backgroundColor)}" />

<div class="dashboardGuideBackground"
     style="background-color: ${resolvedColor};">
     <text:text text="${title}" weight="BOLD" textSize="16" color="white" />
     <div class="dashboardGuideContent">
        <c:if test="${not empty icon}">
            <img src="${icon}" alt="" class="dashboardGuideIcon" />
        </c:if>

        <span class="dashboardGuideValue"
            <c:if test="${not empty bindValue}">data-bind-text="${bindValue}"</c:if>>
            ${value}
        </span>
     </div>
</div>