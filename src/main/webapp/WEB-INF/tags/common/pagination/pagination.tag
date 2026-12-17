<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>

<%-- Props 정의 --%>
<%@ attribute name="bindPage" required="true" %>      <%-- 바인딩할 JS state 키 (예: pageInfo) --%>
<%@ attribute name="onPageChange" required="true" %>  <%-- 페이지 클릭 시 호출할 JS 함수명 --%>
<%@ attribute name="blockSize" required="false" type="java.lang.Integer" %>

<div class="cmm-pagination"
     data-bind-pagination="${bindPage}"
     data-on-page-change="${onPageChange}"
     data-block-size="${empty blockSize ? 5 : blockSize}">

    <%-- 왼쪽 화살표 아이콘 이미지 --%>
    <img src="/images/arrow_left.png" alt="이전" class="pageIconButton cmm-page-prev" />

    <%-- pageButton.tag가 복제되어 들어갈 영역 --%>
    <div class="cmm-page-list">
        <template>
            <button:pageButton page="1" currentPage="1" />
        </template>
    </div>

    <%-- 오른쪽 화살표 아이콘 이미지 --%>
    <img src="/images/arrow_right.png" alt="다음" class="pageIconButton cmm-page-next" />
</div>
