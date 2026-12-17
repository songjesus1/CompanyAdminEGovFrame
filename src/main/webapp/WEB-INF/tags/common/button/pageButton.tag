<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%-- Props 정의 --%>
<%@ attribute name="page" required="true" type="java.lang.Integer" %>
<%@ attribute name="currentPage" required="true" type="java.lang.Integer" %>
<%@ attribute name="onClick" required="false" %>

<div class="pageButton ${page eq currentPage ? '' : 'is-off'}"
    <c:if test="${not empty onClick and page ne currentPage}">onclick="${onClick}"</c:if>>
    <text:text text="${page}" color="${page eq currentPage ? 'white' : 'black'}" />
</div>