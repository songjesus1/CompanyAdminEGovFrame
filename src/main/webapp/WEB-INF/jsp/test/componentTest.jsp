<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>

<%-- 지원하는 컴포넌트만 선택되도록 기본값 처리 --%>
<c:choose>
    <c:when test="${param.component eq 'primarybutton'}">
        <c:set var="component" value="primarybutton" />
    </c:when>
    <c:otherwise>
        <c:set var="component" value="text" />
    </c:otherwise>
</c:choose>

<c:set var="textSize" value="${empty param.textSize ? '14' : param.textSize}" />
<c:set var="color" value="${empty param.color ? '--color-black' : param.color}" />
<c:set var="disabled" value="${param.disabled eq 'true'}" />
<c:set var="leftIcon" value="/images/eye.png" />
<c:set var="rightIcon" value="/images/eye.png" />
<c:set var="sizeType" value="DEFAULT_SIZE" />
<c:set var="fixWidth" value="100" />

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>컴포넌트 테스트</title>

    <link rel="stylesheet" href="<c:url value='/css/common/common.css'/>">
    <link rel="stylesheet" href="<c:url value='/css/common/button/button.css'/>">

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
            background: white;
            cursor: pointer;
        }

        .preview {
            display: flex;
            align-items: center;
            min-height: 120px;
            padding: 24px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }

        .code-example {
            margin-top: 24px;
        }

        .code-example pre {
            margin-top: 8px;
            padding: 16px;
            overflow-x: auto;
            border-radius: 8px;
            background: #f5f5f5;
            line-height: 1.5;
        }

        .code-example code {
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
    </aside>

    <main class="content">
        <h1>
            <c:choose>
                <c:when test="${component eq 'primarybutton'}">Primary Button</c:when>
                <c:otherwise>Text</c:otherwise>
            </c:choose>
            컴포넌트
        </h1>

        <form id="componentForm" method="get" action="<c:url value='/test/component'/>">
            <input type="hidden" name="component" id="component" value="${component}">
            <input type="hidden" name="weight" id="weight" value="${weight}">
            <input type="hidden" name="color" id="color" value="${color}">
            <input type="hidden" name="buttonSize" id="buttonSize" value="${buttonSize}">
            <input type="hidden" name="disabled" id="disabled"
                   value="${disabled ? 'true' : 'false'}">

            <div class="controls">
                <c:if test="${component eq 'text'}">
                    <section class="control-group">
                        <strong>weight</strong>
                        <div class="options">
                            <button type="button" data-name="weight" data-value="REGULAR">Regular</button>
                            <button type="button" data-name="weight" data-value="MEDIUM">Medium</button>
                            <button type="button" data-name="weight" data-value="BOLD">Bold</button>
                        </div>
                    </section>

                    <section class="control-group">
                        <strong>color</strong>
                        <div class="options">
                            <button type="button" data-name="color" data-value="--color-black">
                                Black
                            </button>
                            <button type="button" data-name="color" data-value="red">
                                Red
                            </button>
                            <button type="button" data-name="color" data-value="blue">
                                Blue
                            </button>
                        </div>
                    </section>
                </c:if>

                <c:if test="${component eq 'primarybutton'}">
                    <section class="control-group">
                        <strong>size</strong>
                        <div class="options">
                            <button type="button" data-name="buttonSize" data-value="MEDIUM">
                                Medium
                            </button>
                            <button type="button" data-name="buttonSize" data-value="SMALL">
                                Small
                            </button>
                        </div>
                    </section>

                    <section class="control-group">
                        <strong>disabled</strong>
                        <div class="options">
                            <button type="button" data-name="disabled" data-value="false">
                                Enabled
                            </button>
                            <button type="button" data-name="disabled" data-value="true">
                                Disabled
                            </button>
                        </div>
                    </section>
                </c:if>
            </div>
        </form>

        <section class="preview">
            <c:if test="${component eq 'text'}">
                <text:text
                    text="기본 텍스트 컴포넌트입니다."
                    weight="${weight}"
                    color="${color}"
                    textSize="${textSize}"/>
            </c:if>

            <c:if test="${component eq 'primarybutton'}">
                <button:primarybutton
                    text="확인"
                    buttonSize="${buttonSize}"
                    leftIcon="${leftIcon}"
                    rightIcon="${rightIcon}"
                    disabled="${disabled}" />
            </c:if>
        </section>

        <section class="code-example">
            <h2>사용 예시</h2>

            <c:if test="${component eq 'text'}">
                <pre><code>&lt;text:text
                text="기본 텍스트 컴포넌트입니다."
                weight="<c:out value='${weight}'/>"
                color="<c:out value='${color}'/>"
                textSize="<c:out value='${textSize}'/>" /&gt;</code></pre>
            </c:if>

            <c:if test="${component eq 'primarybutton'}">
                <pre><code>&lt;button:primarybutton
                text="확인"
                buttonSize="<c:out value='${buttonSize}'/>"
                leftIcon="<c:out value='${leftIcon}'/>"
                rightIcon="<c:out value='${rightIcon}'/>"
                sizeType="<c:out value='${sizeType}'/>"
                fixWidth="<c:out value='${fixWidth}'/>"
                disabled="<c:out value='${disabled}'/>"
                onClick="function();" /&gt;</code></pre>
            </c:if>
        </section>
    </main>
</div>

<script>
    document.querySelectorAll("[data-name][data-value]").forEach((button) => {
        button.addEventListener("click", () => {
            const input = document.getElementById(button.dataset.name);

            if (!input) {
                return;
            }

            input.value = button.dataset.value;
            document.getElementById("componentForm").requestSubmit();
        });
    });
</script>
</body>
</html>