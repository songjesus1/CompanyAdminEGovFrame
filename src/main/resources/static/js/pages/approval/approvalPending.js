window.ApprovalPendingPage = window.ApprovalPendingPage || {};

ApprovalPendingPage.state = CommonUtil.createState({
    docTypeCodeId: 0,
    createdStartAt: CommonUtil.getTodayStr(),
    createdEndAt: CommonUtil.getTodayStr(),
    keyword: "",
    approvalPendingList: [],
    selectedPendingIds: [], //선택된 결재 대기함 리스트
    pagination: { //페이지네이션
        page: 1,
        totalPages: 1
    },
    commonCodeList: {
        [CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE] : [],
    }
});

//상태 변경 함수
ApprovalPendingPage.handleInput = function(field, value) {
    ApprovalPendingPage.state[field] = value;
};

//selector 상태 변경 함수
ApprovalPendingPage.onKeywordSelect = function(field, option) {
    if (!option) return;

    ApprovalPendingPage.handleInput(field, option.id);
};

ApprovalPendingPage.onSelectDocType = function(option) {
    ApprovalPendingPage.onKeywordSelect('docTypeCodeId', option);
};

//datepicker 상태 변경 함수
ApprovalPendingPage.onDateChange = function (startDate, endDate){
    ApprovalPendingPage.handleInput('createdStartAt', startDate);
    ApprovalPendingPage.handleInput('createdEndAt', endDate);
}

//페이지네이션 함수
ApprovalPendingPage.changePage = function(nextPage) {
    ApprovalPendingPage.state.pagination = {
        ...ApprovalPendingPage.state.pagination,
        page: nextPage
    }

    ApprovalPendingPage.getPendingList();
};

//checkbox 상태 업데이트
ApprovalPendingPage.toggleSelectedPendingIds = function(item) {
    if (!item) return;

    const currentIds = ApprovalPendingPage.state.selectedPendingIds || [];
    const exists = currentIds.indexOf(item.id) !== -1;

    const nextIds = exists
        ? currentIds.filter(id => id !== item.id)
        : [...currentIds, item.id];

    ApprovalPendingPage.state.selectedPendingIds = nextIds;
};

//api 목록

//결재 대기함 목록 가져오기
ApprovalPendingPage.getPendingList = function (){
    ApiClient.request({
        url: '/api/approval/pending/get-pending-list',
        method: 'GET',
        data: {
            docTypeCodeId: ApprovalPendingPage.state.docTypeCodeId,
            createdStartAt: ApprovalPendingPage.state.createdStartAt,
            createdEndAt: ApprovalPendingPage.state.createdEndAt,
            keyword: ApprovalPendingPage.state.keyword,
            page: ApprovalPendingPage.state.pagination.page
        }
    }).done(function(res) {
        ApprovalPendingPage.state.approvalPendingList = res.data.content;
        ApprovalPendingPage.state.pagination = {
            page: res.data.page,
            totalPages: res.data.totalPages
        };
    });
}

//문서 종류 코드 가져오기
ApprovalPendingPage.getDetailCodeList = function (){
    const codes = [
        CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE,
    ].join(',');

    ApiClient.request({
        url: '/api/common/using-detail-code-list',
        method: 'GET',
        data: {
            groupCodeIds: codes
        }
    }).done(function(res) {
        const data = res.data;

        ApprovalPendingPage.state.commonCodeList = {
            [CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE] : [
                CommonUtil.allDetailCode,
                ...data[CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE]
            ],
        }
    });
}

$(document).ready(function() {
    ApprovalPendingPage.getDetailCodeList();
    ApprovalPendingPage.getPendingList();
});