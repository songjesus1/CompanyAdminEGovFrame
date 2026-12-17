<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%-- Props 정의 --%>
<%@ attribute name="placeholder" required="false" %>    <%-- 선택 전 기본 안내 문구 --%>
<%@ attribute name="bindOptions" required="true" %>     <%-- 드롭다운 옵션 배열 state 키 (예: roleOptions) --%>
<%@ attribute name="bindValue" required="true" %>       <%-- 선택된 값 state 키 (예: selectedRole) --%>
<%@ attribute name="labelField" required="false" %>     <%-- 옵션 객체에서 화면에 보여줄 키 (기본값: label) --%>
<%@ attribute name="valueField" required="false" %>     <%-- 옵션 객체에서 실제 값으로 쓸 키 (기본값: value) --%>
<%@ attribute name="onSelect" required="false" %>       <%-- 항목 선택 시 실행할 JS 핸들러 --%>
<%@ attribute name="sizeType" required="false" type="com.example.companyadmin.global.enums.SizeType" %>
<%@ attribute name="fixWidth" required="false" type="java.lang.Integer" %>
<%@ attribute name="disabled" required="false" type="java.lang.Boolean" %>

<c:set var="computedWidth" value="${empty sizeType ? '100%' : sizeType.getComponentWidth(fixWidth)}" />

<div class="cmm-selector ${disabled ? 'is-disabled' : ''}"
     data-bind-selector="${bindValue}"
     data-label-field="${empty labelField ? 'label' : labelField}"
     data-value-field="${empty valueField ? 'value' : valueField}"
     <c:if test="${not empty onSelect}">data-on-select="${onSelect}"</c:if>
     <c:if test="${not empty computedWidth}">style="width: ${computedWidth};"</c:if>>

    <%-- 클릭 가능한 셀렉터 박스 (이미지 디자인) --%>
    <div class="cmm-selector__box ${disabled ? 'is-disabled' : ''}" onclick="CommonUtil.toggleSelector(this, event)">
        <span class="cmm-selector__text is-placeholder"
              data-placeholder="${empty placeholder ? '선택하세요' : placeholder}">
            ${empty placeholder ? '선택하세요' : placeholder}
        </span>
        <img src="/images/arrow_down.png" alt="열기" class="cmm-selector__arrow" />
    </div>

    <%-- 아래 뷰를 덮으면서 펼쳐지는 드롭다운 리스트뷰 --%>
    <ul class="cmm-selector__list" data-bind-selector-options="${bindOptions}">
        <template>
            <li class="cmm-selector__item" onclick="CommonUtil.selectSelectorItem(this, event)"></li>
        </template>
    </ul>
</div>
