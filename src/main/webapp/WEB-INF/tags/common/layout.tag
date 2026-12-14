<%-- /WEB-INF/tags/common/layout.tag --%>
<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>스마트자산</title>
    <link rel="stylesheet" href="/css/common/common.css">
    <script src="/webjars/jquery/3.7.1/jquery.min.js"></script>

    <%-- api.js 로드 직전에 전역 설정 객체 주입 --%>
    <script>
        window.APP_CONFIG = {
            API_BASE_URL: '${apiBaseUrl}'
        };
    </script>
    <script src="/js/common/common.js"></script>
    <script src="/js/common/api.js"></script>
</head>
<body style="display: flex;">
    <%-- 왼쪽 사이드바 고정 배치 --%>
    <cmm:sidebar activePath="${activePath}" />

    <%-- 오른쪽 실제 페이지 본문 --%>
    <main style="flex: 1;">
        <jsp:doBody />
    </main>
</body>
</html>
