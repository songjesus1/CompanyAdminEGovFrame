window.ApprovalWritePage = window.ApprovalWritePage || {};

//페이지 상태
ApprovalWritePage.state = CommonUtil.createState({
    userInfo: {
        name: "",
        department: "",
        userInfo: ""
    },
    today: CommonUtil.getTodayStr(),
    docTypeCodeId: 0,
    title: "",
    commonCodeList: {
        [CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE] : [],
    }
});

//상태 변경 함수
ApprovalWritePage.handleInput = function(field, value) {
    ApprovalWritePage.state[field] = value;
};

//selector 상태 변경 함수
ApprovalWritePage.onSelectDocType = function(option) {
    ApprovalWritePage.handleInput('docTypeCodeId', option.id);
};

//로그인한 사원 정보 가져오기
ApprovalWritePage.getUserInfo = function (){
    ApiClient.request({
        url: '/api/common/user-info',
        method: 'GET',
        data: {}
    }).done(function(res) {
        ApprovalWritePage.state.userInfo = res.data;
    });
}

//문서 종류 코드 가져오기
ApprovalWritePage.getDetailCodeList = function (){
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
        ApprovalWritePage.state.commonCodeList = data;

        ApprovalWritePage.state.docTypeCodeId = data[CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE][0].id;
    });
}

$(document).ready(function() {
    ApprovalWritePage.getDetailCodeList();
    ApprovalWritePage.getUserInfo();
});