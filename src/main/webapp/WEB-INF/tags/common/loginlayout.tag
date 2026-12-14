<%-- /WEB-INF/tags/common/loginlayout.tag --%>
<%@ tag language="java" pageEncoding="UTF-8" %>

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
<body style="display: flex; justify-content: center; align-items: center; width: 100vw; height: 100vh;">
    <main>
        <jsp:doBody />
    </main>
</body>
</html>
