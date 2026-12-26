<%-- /WEB-INF/tags/common/layout.tag --%>
<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>스마트자산</title>
    <link rel="stylesheet" href="/css/common/common.css">
    <script src="https://cdn.sheetjs.com/xlsx-0.20.3/package/dist/xlsx.full.min.js"></script>
    <script src="/webjars/jquery/3.7.1/jquery.min.js"></script>

    <%-- api.js 로드 직전에 전역 설정 객체 주입 --%>
    <script>
        window.APP_CONFIG = {
            API_BASE_URL: '${apiBaseUrl}'
        };
    </script>
    <script src="/js/common/common.js"></script>
    <script src="/js/common/api.js"></script>

    <script>
        CommonUtil.DEPARTMENT_GROUP_CODE  = '<%= CommonCodeUtils.DEPARTMENT_GROUP_CODE %>';
        CommonUtil.JOB_GRADE_GROUP_CODE   = '<%= CommonCodeUtils.JOB_GRADE_GROUP_CODE %>';
        CommonUtil.AUTH_GROUP_GROUP_CODE  = '<%= CommonCodeUtils.AUTH_GROUP_GROUP_CODE %>';
        CommonUtil.DETAIL_AUTH_GROUP_CODE = '<%= CommonCodeUtils.DETAIL_AUTH_GROUP_CODE %>';
        CommonUtil.ASSET_TYPE_GROUP_CODE = '<%= CommonCodeUtils.ASSET_TYPE_GROUP_CODE %>';
        CommonUtil.ASSET_STATUS_GROUP_CODE = '<%= CommonCodeUtils.ASSET_STATUS_GROUP_CODE %>';
        CommonUtil.WARRANTY_PERIOD_GROUP_CODE = '<%= CommonCodeUtils.WARRANTY_PERIOD_GROUP_CODE %>';
        CommonUtil.APPROVAL_STATUS_GROUP_CODE = '<%= CommonCodeUtils.APPROVAL_STATUS %>';
        CommonUtil.DRAFT_APPROVAL_TYPE_GROUP_CODE = '<%= CommonCodeUtils.DRAFT_APPROVAL_TYPE %>';
        CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE = '<%= CommonCodeUtils.PROPOSAL_DOCUMENT_TYPE %>';

        CommonUtil.ASSET_STATUS_USING = '<%= CommonCodeUtils.ASSET_STATUS_USING %>';
        CommonUtil.ASSET_RETURN_CODE = '<%= CommonCodeUtils.ASSET_RETURN_CODE %>';
        CommonUtil.ASSET_REPAIR_CODE = '<%= CommonCodeUtils.ASSET_REPAIR_CODE %>';
    </script>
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
