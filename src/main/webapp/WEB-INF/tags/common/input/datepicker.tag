<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>

<%-- Props 정의 --%>
<%@ attribute name="title" required="false" %>          <%-- 상단 라벨 (예: 구매일) --%>
<%@ attribute name="isRange" required="false" type="java.lang.Boolean" %> <%-- false: 날짜 1개(기본값), true: 시작일~종료일 2개 --%>
<%@ attribute name="bindStart" required="true" %>       <%-- 시작일(또는 단일 날짜) JS state 키 --%>
<%@ attribute name="bindEnd" required="false" %>        <%-- 종료일 JS state 키 (isRange="true"일 때 필수) --%>
<%@ attribute name="onSave" required="false" %>         <%-- 저장 버튼 클릭 시 실행할 추가 콜백 --%>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="disabled" required="false" type="java.lang.Boolean" %>

<c:set var="rangeMode" value="${not empty isRange and isRange}" />
<c:set var="computedWidth" value="${empty sizeType ? '100%' : sizeType.getComponentWidth(fixWidth)}" />

<div class="cmm-datepicker ${disabled ? 'is-disabled' : ''}"
     data-is-range="${rangeMode}"
     data-bind-start="${bindStart}"
     <c:if test="${rangeMode and not empty bindEnd}">data-bind-end="${bindEnd}"</c:if>
     <c:if test="${not empty onSave}">data-on-save="${onSave}"</c:if>
     <c:if test="${not empty computedWidth}">style="width: ${computedWidth};"</c:if>>

    <%-- 상단 라벨 --%>
    <c:if test="${not empty title}">
        <text:text text="${title}" weight="BOLD" textSize="16" />
    </c:if>

    <%-- 날짜 표시 본체 (다시 클릭 시 저장 없이 닫힘) --%>
    <div class="cmm-datepicker__box ${disabled ? 'is-disabled' : ''}" onclick="CommonUtil.toggleDatePicker(this, event)">
        <span class="cmm-datepicker__display"></span>
        <img src="/images/calendar.png" alt="달력" class="cmm-datepicker__icon" />
    </div>

    <%-- 클릭 시 펼쳐지는 달력 팝오버 (저장 버튼 포함) --%>
    <div class="cmm-datepicker__popover" onclick="event.stopPropagation();">
        <div class="cmm-datepicker__calendars">
            <%-- 시작일(또는 단일) 달력 --%>
            <div class="cmm-calendar" data-role="start"></div>

            <%-- isRange="true"일 때만 두 번째 종료일 달력 렌더링 --%>
            <c:if test="${rangeMode}">
                <div class="cmm-calendar" data-role="end"></div>
            </c:if>
        </div>

        <div class="cmm-datepicker__footer">
            <button:primarybutton
                text="저장"
                componentSize="SMALL"
                onClick="CommonUtil.saveDatePicker(this)" />
        </div>
    </div>
</div>
