<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="dashboard" tagdir="/WEB-INF/tags/common/dashboard" %>
<%@ taglib prefix="pagination" tagdir="/WEB-INF/tags/common/pagination" %>

<%-- 지원하는 컴포넌트 이름만 허용하고, 나머지는 text로 처리 --%>
<c:choose>
    <c:when test="${param.component eq 'primarybutton'}">
        <c:set var="component" value="primarybutton" />
    </c:when>
    <c:when test="${param.component eq 'outlinedButton'}">
        <c:set var="component" value="outlinedButton" />
    </c:when>
    <c:when test="${param.component eq 'pageButton'}">
        <c:set var="component" value="pageButton" />
    </c:when>
    <c:when test="${param.component eq 'textfield'}">
        <c:set var="component" value="textfield" />
    </c:when>
    <c:when test="${param.component eq 'textBox'}">
        <c:set var="component" value="textBox" />
    </c:when>
    <c:when test="${param.component eq 'radioButton'}">
        <c:set var="component" value="radioButton" />
    </c:when>
    <c:when test="${param.component eq 'checkbox'}">
        <c:set var="component" value="checkbox" />
    </c:when>
    <c:when test="${param.component eq 'selector'}">
        <c:set var="component" value="selector" />
    </c:when>
    <c:when test="${param.component eq 'datepicker'}">
        <c:set var="component" value="datepicker" />
    </c:when>
    <c:when test="${param.component eq 'dashboardGuide'}">
        <c:set var="component" value="dashboardGuide" />
    </c:when>
    <c:when test="${param.component eq 'pagination'}">
        <c:set var="component" value="pagination" />
    </c:when>
    <c:otherwise>
        <c:set var="component" value="text" />
    </c:otherwise>
</c:choose>

<%-- 요청 파라미터 기본값 --%>
<c:set var="color" value="${empty param.color ? '--color-black' : param.color}" />
<c:set var="textColor" value="${empty param.textColor ? '--color-black' : param.textColor}" />
<c:set var="backgroundColor" value="${empty param.backgroundColor ? '--color-black' : param.backgroundColor}" />
<c:set var="borderColor" value="${empty param.borderColor ? '--color-gray' : param.borderColor}" />
<c:set var="textSize" value="${empty param.textSize ? '14' : param.textSize}" />
<c:set var="sizeType" value="${empty param.sizeType ? 'DEFAULT_SIZE' : param.sizeType}" />
<c:set var="fixWidth" value="${empty param.fixWidth ? '100' : param.fixWidth}" />
<c:set var="leftIcon" value="${empty param.leftIcon ? '/images/eye.png' : param.leftIcon}" />
<c:set var="rightIcon" value="${empty param.rightIcon ? '/images/eye.png' : param.rightIcon}" />
<c:set var="icon" value="${empty param.icon ? '/images/eye.png' : param.icon}" />
<c:set var="disabled" value="${param.disabled eq 'true'}" />
<c:set var="isChecked" value="${param.isChecked eq 'true'}" />
<c:set var="isRange" value="${param.isRange eq 'true'}" />
<c:set var="isUnderLine" value="${param.isUnderLine eq 'true'}" />
<c:set var="type" value="${empty param.type ? 'text' : param.type}" />
<c:set var="value" value="${empty param.value ? '' : param.value}" />
<c:set var="placeholder" value="${empty param.placeholder ? '' : param.placeholder}" />
<c:set var="page" value="${empty param.page ? '1' : param.page}" />
<c:set var="currentPage" value="${empty param.currentPage ? '1' : param.currentPage}" />
<c:set var="blockSize" value="${empty param.blockSize ? '5' : param.blockSize}" />
<c:set var="maxLength" value="${empty param.maxLength ? '300' : param.maxLength}" />

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>컴포넌트 테스트</title>

    <script src="/webjars/jquery/3.7.1/jquery.min.js"></script>
    <script src="/js/common/common.js"></script>
    <link rel="stylesheet" href="<c:url value='/css/common/common.css'/>">

    <style>
        body {
            margin: 0;
            font-family: sans-serif;
            color: #222;
        }

        .page {
            display: flex;
            min-height: 100vh;
        }

        .sidebar {
            box-sizing: border-box;
            width: 220px;
            padding: 24px 16px;
            border-right: 1px solid #ddd;
        }

        .sidebar h2 {
            margin: 0 0 16px;
            font-size: 18px;
        }

        .sidebar button {
            display: block;
            width: 100%;
            margin-bottom: 8px;
            padding: 10px 12px;
            border: 1px solid #ddd;
            border-radius: 6px;
            background: #fff;
            text-align: left;
            cursor: pointer;
        }

        .sidebar button.active {
            border-color: #333;
            background: #f2f2f2;
            font-weight: bold;
        }

        .content {
            flex: 1;
            min-width: 0;
            padding: 32px;
        }

        .content h1 {
            margin-top: 0;
        }

        .controls {
            display: flex;
            flex-wrap: wrap;
            gap: 24px;
            margin-bottom: 24px;
        }

        .control-group {
            min-width: 180px;
        }

        .control-group strong {
            display: block;
            margin-bottom: 8px;
        }

        .options {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
        }

        .options button {
            padding: 8px 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
            background: #fff;
            cursor: pointer;
        }

        .field {
            display: block;
            margin-top: 8px;
        }

        .field input {
            box-sizing: border-box;
            width: 240px;
            max-width: 100%;
            margin-top: 4px;
            padding: 8px;
        }

        .preview {
            display: flex;
            align-items: center;
            min-height: 120px;
            padding: 24px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .option-reference,
        .code-example {
            margin-top: 28px;
        }

        .option-reference table {
            width: 100%;
            margin-top: 12px;
            border-collapse: collapse;
            text-align: left;
        }

        .option-reference th,
        .option-reference td {
            padding: 10px 12px;
            border: 1px solid #ddd;
            vertical-align: top;
        }

        .option-reference th {
            background: #f5f5f5;
        }

        .code-example pre {
            margin-top: 8px;
            padding: 16px;
            overflow-x: auto;
            border-radius: 8px;
            background: #f5f5f5;
            line-height: 1.5;
        }

        .code-example code,
        .option-reference code {
            font-family: monospace;
        }
    </style>
</head>
<body>
<div class="page">
    <aside class="sidebar">
        <h2>컴포넌트</h2>

        <button
            type="button"
            class="${component eq 'text' ? 'active' : ''}"
            data-name="component"
            data-value="text">
            Text
        </button>

        <button
            type="button"
            class="${component eq 'primarybutton' ? 'active' : ''}"
            data-name="component"
            data-value="primarybutton">
            Primary Button
        </button>

        <button
            type="button"
            class="${component eq 'outlinedButton' ? 'active' : ''}"
            data-name="component"
            data-value="outlinedButton">
            Outlined Button
        </button>

        <button
            type="button"
            class="${component eq 'pageButton' ? 'active' : ''}"
            data-name="component"
            data-value="pageButton">
            Page Button
        </button>

        <button
            type="button"
            class="${component eq 'pagination' ? 'active' : ''}"
            data-name="component"
            data-value="pagination">
            Pagination
        </button>

        <button
            type="button"
            class="${component eq 'textfield' ? 'active' : ''}"
            data-name="component"
            data-value="textfield">
            Text Field
        </button>

        <button
            type="button"
            class="${component eq 'textBox' ? 'active' : ''}"
            data-name="component"
            data-value="textBox">
            Text Box
        </button>

        <button
            type="button"
            class="${component eq 'radioButton' ? 'active' : ''}"
            data-name="component"
            data-value="radioButton">
            RadioButton
        </button>

        <button
            type="button"
            class="${component eq 'checkbox' ? 'active' : ''}"
            data-name="component"
            data-value="checkbox">
            Checkbox
        </button>

        <button
            type="button"
            class="${component eq 'selector' ? 'active' : ''}"
            data-name="component"
            data-value="selector">
            Selector
        </button>

        <button
            type="button"
            class="${component eq 'datepicker' ? 'active' : ''}"
            data-name="component"
            data-value="datepicker">
            DatePicker
        </button>

        <button
            type="button"
            class="${component eq 'dashboardGuide' ? 'active' : ''}"
            data-name="component"
            data-value="dashboardGuide">
            DashboardGuide
        </button>
    </aside>

    <main class="content">
        <h1>
            <c:choose>
                <c:when test="${component eq 'primarybutton'}">Primary Button</c:when>
                <c:when test="${component eq 'outlinedButton'}">Outlined Button</c:when>
                <c:when test="${component eq 'pageButton'}">Page Button</c:when>
                <c:when test="${component eq 'pagination'}">Pagination</c:when>
                <c:when test="${component eq 'textfield'}">Text Field</c:when>
                <c:when test="${component eq 'textBox'}">Text Box</c:when>
                <c:when test="${component eq 'radioButton'}">RadioButton</c:when>
                <c:when test="${component eq 'checkbox'}">Checkbox</c:when>
                <c:when test="${component eq 'selector'}">Selector</c:when>
                <c:when test="${component eq 'datepicker'}">DatePicker</c:when>
                <c:when test="${component eq 'dashboardGuide'}">DashboardGuide</c:when>
                <c:otherwise>Text</c:otherwise>
            </c:choose>
            컴포넌트
        </h1>

        <form id="componentForm" method="get" action="<c:url value='/test/component'/>">
            <%-- 선택 컴포넌트 --%>
            <input type="hidden" name="component" id="component" value="${component}">

            <%-- TestViewController가 enum으로 바인딩하는 값 --%>
            <input type="hidden" name="weight" id="weight" value="${weight}">
            <input type="hidden" name="componentSize" id="componentSize" value="${componentSize}">

            <%-- 나머지 컴포넌트 옵션 --%>
            <input type="hidden" name="color" id="color" value="${color}">
            <input type="hidden" name="textColor" id="textColor" value="${textColor}">
            <input type="hidden" name="backgroundColor" id="backgroundColor" value="${backgroundColor}">
            <input type="hidden" name="borderColor" id="borderColor" value="${borderColor}">
            <input type="hidden" name="textSize" id="textSize" value="${textSize}">
            <input type="hidden" name="sizeType" id="sizeType" value="${sizeType}">
            <input type="hidden" name="fixWidth" id="fixWidth" value="${fixWidth}">
            <input type="hidden" name="leftIcon" id="leftIcon" value="${leftIcon}">
            <input type="hidden" name="rightIcon" id="rightIcon" value="${rightIcon}">
            <input type="hidden" name="icon" id="icon" value="${icon}">
            <input type="hidden" name="disabled" id="disabled"
                   value="${disabled ? 'true' : 'false'}">
            <input type="hidden" name="isChecked" id="isChecked"
                   value="${isChecked ? 'true' : 'false'}">
            <input type="hidden" name="isRange" id="isRange"
                   value="${isRange ? 'true' : 'false'}">
            <input type="hidden" name="isUnderLine" id="isUnderLine"
                   value="${isUnderLine ? 'true' : 'false'}">
            <input type="hidden" name="type" id="type" value="${type}">
            <input type="hidden" name="value" id="value" value="${value}">
            <input type="hidden" name="placeholder" id="placeholder" value="${placeholder}">
            <input type="hidden" name="page" id="page" value="${page}">
            <input type="hidden" name="currentPage" id="currentPage" value="${currentPage}">
            <input type="hidden" name="blockSize" id="blockSize" value="${blockSize}">
            <input type="hidden" name="maxLength" id="maxLength" value="${maxLength}">

            <%-- 컴포넌트별 옵션, 미리보기, 문서 --%>
            <%@ include file="/WEB-INF/jsp/test/components/text/text.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/button/primarybutton.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/button/outlinedButton.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/button/pageButton.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/pagination/pagination.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/input/textfield.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/input/textBox.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/input/radioButton.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/input/checkbox.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/input/selector.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/input/datepicker.jspf" %>
            <%@ include file="/WEB-INF/jsp/test/components/dashboard/dashboardGuide.jspf" %>
        </form>
    </main>
</div>

<script>
    const form = document.getElementById("componentForm");

    document.querySelectorAll("[data-name][data-value]").forEach((button) => {
        button.addEventListener("click", () => {
            const input = document.getElementById(button.dataset.name);

            if (!input) {
                return;
            }

            input.value = button.dataset.value;
            form.requestSubmit();
        });
    });

    document.querySelectorAll("[data-name][data-input]").forEach((input) => {
        input.addEventListener("change", () => {
            const hiddenInput = document.getElementById(input.dataset.name);

            if (!hiddenInput) {
                return;
            }

            hiddenInput.value = input.value;
            form.requestSubmit();
        });
    });
</script>
</body>
</html>