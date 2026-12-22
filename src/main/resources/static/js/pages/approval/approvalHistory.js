window.ApprovalHistoryPage = window.ApprovalHistoryPage || {};

//페이지 상태
ApprovalHistoryPage.state = CommonUtil.createState({
    approvalTypeCodeId: 0, // 구분
    proposalCreatedStartAt: CommonUtil.getTodayStr(), //기안일 날짜 검색
    proposalCreatedEndAt: CommonUtil.getTodayStr(),
    approvalStatusCodeId: 0,
    keyword: "",
    approvalHistoryList: [],
    approvalPagination: { //페이지네이션
        page: 1,
        totalPages: 1
    },
    commonCodeList: {
        [CommonUtil.APPROVAL_STATUS_GROUP_CODE] : [],
        [CommonUtil.DRAFT_APPROVAL_TYPE_GROUP_CODE]: [],
    }
});

//상태 변경 함수
ApprovalHistoryPage.handleInput = function(field, value) {
    ApprovalHistoryPage.state[field] = value;
};

//selector 상태 변경 함수
ApprovalHistoryPage.onKeywordSelect = function(field, option) {
    if (!option) return;

    ApprovalHistoryPage.handleInput(field, option.id);
};

ApprovalHistoryPage.onSelectApprovalStatus = function(option) {
    ApprovalHistoryPage.onKeywordSelect('approvalStatusCodeId', option);
};

ApprovalHistoryPage.onSelectApprovalType = function(option) {
    ApprovalHistoryPage.onKeywordSelect('approvalTypeCodeId', option);
};

//페이지네이션 함수
ApprovalHistoryPage.changePage = function(nextPage) {
    ApprovalHistoryPage.state.approvalPagination = {
        ...ApprovalHistoryPage.state.approvalPagination,
        page: nextPage
    }

    ApprovalHistoryPage.getApprovalHistoryList();
};

//datepicker 상태 변경 함수
ApprovalHistoryPage.onDateChange = function (startDate, endDate){
    ApprovalHistoryPage.handleInput('proposalCreatedStartAt', startDate);
    ApprovalHistoryPage.handleInput('proposalCreatedEndAt', endDate);
}

//api 목록

// 기안/결재 이력 목록
ApprovalHistoryPage.getApprovalHistoryList = function (){
    ApiClient.request({
        url: '/api/approval/history/list',
        method: 'GET',
        data: {
            approvalTypeCodeId: ApprovalHistoryPage.state.approvalTypeCodeId,
            proposalCreatedStartAt: ApprovalHistoryPage.state.proposalCreatedStartAt,
            proposalCreatedEndAt: ApprovalHistoryPage.state.proposalCreatedEndAt,
            approvalStatusCodeId: ApprovalHistoryPage.state.approvalStatusCodeId,
            keyword: ApprovalHistoryPage.state.keyword,
            page: ApprovalHistoryPage.state.approvalPagination.page
        }
    }).done(function(res) {
        ApprovalHistoryPage.state.approvalHistoryList = res.data.content;
        ApprovalHistoryPage.state.approvalPagination = {
            page: res.data.page,
            totalPages: res.data.totalPages
        };
    });
}

//기안/결재 구분 및 문서 상태 코드 가져오기
ApprovalHistoryPage.getDetailCodeList = function (){
    const codes = [
        CommonUtil.APPROVAL_STATUS_GROUP_CODE,
        CommonUtil.DRAFT_APPROVAL_TYPE_GROUP_CODE,
    ].join(',');

    ApiClient.request({
        url: '/api/common/using-detail-code-list',
        method: 'GET',
        data: {
            groupCodeIds: codes
        }
    }).done(function(res) {
        const data = res.data;

        ApprovalHistoryPage.state.commonCodeList = {
            [CommonUtil.APPROVAL_STATUS_GROUP_CODE] : [
                CommonUtil.allDetailCode,
                ...data[CommonUtil.APPROVAL_STATUS_GROUP_CODE]
            ],
            [CommonUtil.DRAFT_APPROVAL_TYPE_GROUP_CODE] : [
                CommonUtil.allDetailCode,
                ...data[CommonUtil.DRAFT_APPROVAL_TYPE_GROUP_CODE]
            ]
        }
    });
}

$(document).ready(function() {
    ApprovalHistoryPage.getDetailCodeList();
    ApprovalHistoryPage.getApprovalHistoryList();
});