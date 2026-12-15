<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="dashboard" tagdir="/WEB-INF/tags/common/dashboard" %>

<cmm:layout>
    <div class="contentContainer">
        <%-- 제목 --%>
        <text:text
            text="통합 대시보드"
            weight="BOLD"
            color="black"
            textSize="20" />

        <%-- 통계 부분 --%>
        <div style="display: flex; gap: 10px;">
            <dashboard:dashboardGuide
                title="결재 대기 문서"
                backgroundColor="--color-primary-blue"
                icon="/images/logo.png"
                bindValue="stat.pendingProposalCount" />
            <dashboard:dashboardGuide
                title="진행 중인 내 기안"
                backgroundColor="--color-primary-green"
                icon="/images/greenarrow.png"
                bindValue="stat.pendingMyProposalCount" />
            <dashboard:dashboardGuide
                title="보유 자산 현황"
                backgroundColor="--color-primary-yellow"
                icon="/images/monitor.png"
                bindValue="stat.myRetentionAssetCount" />
            <dashboard:dashboardGuide
                title="수리/반납 예정"
                backgroundColor="--color-primary-red"
                icon="/images/toolbox.png"
                bindValue="stat.repairOrReturnPlannedCount" />
        </div>


        <div class="grayOutlineSection">
            <text:text
                text="최근 결재 진행 현황"
                weight="BOLD"
                color="black"
                textSize="16" />
            <table class="cmm-table cmm-table--fixed">
                <colgroup>
                    <col style="width: 120px;">  <%-- 문서 번호 --%>
                    <col style="width: 200px;">  <%-- 제목 --%>
                    <col style="width: 150px;">  <%-- 기안자 --%>
                    <col style="width: 100px;">  <%-- 최종 수정일 --%>
                    <col style="width: 80px;">  <%-- 상태 --%>
                </colgroup>
                <thead>
                    <tr>
                        <th>문서 번호</th>
                        <th>제목</th>
                        <th>기안자</th>
                        <th>최종 수정일</th>
                        <th>상태</th>
                    </tr>
                </thead>
                <tbody data-bind-list="proposalList" data-empty-text="조회된 문서가 없습니다.">
                    <template>
                        <tr class="cmm-table__row">
                            <td data-field="docNumber"></td>
                            <td class="is-align-start" data-field="title"></td>
                            <td data-field="proposalAdminUserName"></td>
                            <td data-field="lastModifiedDt"></td>
                            <td data-field="approvalStatus"></td>
                        </tr>
                    </template>
                </tbody>
            </table>
        </div>
    </div>

    <script src="/js/pages/dashboard.js"></script>
</cmm:layout>