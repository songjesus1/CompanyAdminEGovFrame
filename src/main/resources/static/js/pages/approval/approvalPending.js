window.ApprovalPendingPage = window.ApprovalPendingPage || {};

ApprovalPendingPage.state = CommonUtil.createState({
    docTypeCodeId: 0,
    createdStartAt: CommonUtil.getTodayStr(),
    createdEndAt: CommonUtil.getTodayStr(),
    keyword: "",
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

//api 목록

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
});