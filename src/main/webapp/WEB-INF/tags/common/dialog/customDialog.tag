<%-- /WEB-INF/tags/common/dialog/customDialog.tag --%>
<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%-- Props 정의 --%>
<%@ attribute name="title" required="true" %>
<%@ attribute name="bindOpen" required="true" %>          <%-- 바인딩할 JS 상태 변수명 (예: isModalOpen) --%>
<%@ attribute name="onClose" required="true" %>           <%-- 닫을 때 실행할 JS 함수 (예: AssetPage.closeModal()) --%>

<%-- 배경 딤(Dim) 오버레이: 배경 클릭 시 onClose 실행 --%>
<div class="cmm-dialog-overlay"
     data-bind-open="${bindOpen}"
     style="display: none;"
     onclick="${onClose}">

    <%-- 모달 카드 본체: 내부 클릭 시 배경으로 이벤트 전파 차단 --%>
    <div class="cmm-dialog-box"
         style="width: 800px;"
         onclick="event.stopPropagation();">

        <%-- 상단 헤더 영역 --%>
        <div class="cmm-dialog__header">
            <div style="flex: 1; display: flex; justify-content: center;">
                <text:text text="${title}" weight="BOLD" textSize="20" color="--color-white" />
            </div>
            <img src="/images/close.png" alt="" class="cmm-dialog__close-btn" onclick="${onClose}" />
        </div>

        <%-- 본문 콘텐츠 영역 --%>
        <div class="cmm-dialog__body">
            <jsp:doBody />
        </div>
    </div>
</div>
