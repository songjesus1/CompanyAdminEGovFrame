<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Spring Boot 3.x (Jakarta EE) 기준 JSTL URI --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>게시글 목록</title>
    <%-- WebMvcConfig에 등록한 static 리소스 경로 사용 --%>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>

    <h1>게시글 목록 (총 ${pageData.totalElements}건)</h1>

    <table>
        <thead>
            <tr>
                <th>번호</th>
                <th>제목</th>
                <th>작성자</th>
                <th>작성일</th>
            </tr>
        </thead>
        <tbody>
            <%-- JSTL 조건문 및 반복문 예시 --%>
            <c:choose>
                <c:when test="${empty pageData.content}">
                    <tr>
                        <td colspan="4">등록된 게시글이 없습니다.</td>
                    </tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="item" items="${pageData.content}" varStatus="status">
                        <tr>
                            <td>${item.id}</td>
                            <td>
                                <%-- XSS 방지를 위해 c:out 사용 권장 --%>
                                <a href="<c:url value='/board/${item.id}'/>">
                                    <c:out value="${item.title}"/>
                                </a>
                            </td>
                            <td><c:out value="${item.createdBy}"/></td>
                            <td>${item.createdAt}</td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>

    <%-- 공통 JS 호출 (REST API 연동 등) --%>
    <script src="<c:url value='/js/common.js'/>"></script>
</body>
</html>
