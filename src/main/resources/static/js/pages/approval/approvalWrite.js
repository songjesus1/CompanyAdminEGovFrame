window.ApprovalWritePage = window.ApprovalWritePage || {};
window.ApprovalWriteAssetSelectModal = window.ApprovalWriteAssetSelectModal || {};

//페이지 상태
ApprovalWritePage.state = CommonUtil.createState({
    isAssetSelectModalOpen: false, //자산 검색 및 선택 다이얼로그 상태
    userInfo: {
        name: "",
        department: "",
        userInfo: ""
    },
    selectedAssetInfo: [],
    today: CommonUtil.getTodayStr(),
    docTypeCodeId: 0,
    title: "",
    targetCompletionDt: CommonUtil.getTodayStr(),
    reason: "",
    comment: "",
    commonCodeList: {
        [CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE] : [],
    }
});

//자산 검색 및 선택 다이얼로그 상태
ApprovalWriteAssetSelectModal.state = CommonUtil.createState({
    selectedAssetId: 0,
    typeCodeId: 0,
    keyword: "",
    assetList: [],
    assetPagination: { //자산 페이지네이션
        page: 1,
        totalPages: 1
    },
    commonCodeList: {
        [CommonUtil.ASSET_TYPE_GROUP_CODE] : [],
    }
});

//상태 변경 함수
ApprovalWritePage.handleInput = function(field, value) {
    ApprovalWritePage.state[field] = value;
};

ApprovalWriteAssetSelectModal.handleInput = function(field, value) {
    ApprovalWriteAssetSelectModal.state[field] = value;
};

//selector 상태 변경 함수
ApprovalWritePage.onSelectDocType = function(option) {
    ApprovalWritePage.handleInput('docTypeCodeId', option.id);
};

ApprovalWriteAssetSelectModal.onSelectAssetType = function(option) {
    ApprovalWriteAssetSelectModal.handleInput('typeCodeId', option.id);
};

//각 모달 여는 함수들
ApprovalWritePage.openAssetSelectModal = function (){
    ApprovalWritePage.state.isAssetSelectModalOpen = true;

    ApprovalWritePage.getAssetList();
}

ApprovalWritePage.closeAssetSelectModal = function (){
    ApprovalWritePage.state.isAssetSelectModalOpen = false;
}

//자산 리스트 - 자산 선택 함수
ApprovalWriteAssetSelectModal.selectAsset = function(item) {
    if (!item) return;

    ApprovalWriteAssetSelectModal.state.selectedAssetId = item.id;
};

//자산 리스트 - 페이지네이션 함수
ApprovalWriteAssetSelectModal.changePage = function(nextPage) {
    ApprovalWriteAssetSelectModal.state.assetPagination = {
        ...ApprovalWriteAssetSelectModal.state.assetPagination,
        page: nextPage
    }

    ApprovalWritePage.getAssetList();
};

//datepicker 상태 변경 함수
ApprovalWriteAssetSelectModal.onDateChange = function (startDate){
    ApprovalWriteAssetSelectModal.handleInput('targetCompletionDt', startDate);
}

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

//자산 목록 가져오기
ApprovalWritePage.getAssetList = function (){
    ApiClient.request({
        url: '/api/approval/proposal-write/search-assets',
        method: 'GET',
        data: {
            docTypeCodeId: ApprovalWritePage.state.docTypeCodeId,
            typeCodeId: ApprovalWriteAssetSelectModal.state.typeCodeId,
            keyword: ApprovalWriteAssetSelectModal.state.keyword,
            page: ApprovalWriteAssetSelectModal.state.assetPagination.page
        }
    }).done(function(res) {
        const list = res.data.content;
        ApprovalWriteAssetSelectModal.state.assetList = list;
        ApprovalWriteAssetSelectModal.state.assetPagination = {
            page: res.data.page,
            totalPages: res.data.totalPages
        }

        if (list && list.length > 0) {
            ApprovalWriteAssetSelectModal.selectAsset(list[0]);
        } else {
            ApprovalWriteAssetSelectModal.state.selectedAssetId = 0;
        }
    });
}

//자산 상세정보 가져오기
ApprovalWritePage.getAssetDetail = function (){
    ApiClient.request({
        url: '/api/approval/proposal-write/get-asset-detail',
        method: 'GET',
        data: {
            id: ApprovalWriteAssetSelectModal.state.selectedAssetId
        }
    }).done(function(res) {
        ApprovalWritePage.state.selectedAssetInfo = [res.data];
        ApprovalWritePage.closeAssetSelectModal();
    });
}

//문서 종류 코드 가져오기
ApprovalWritePage.getDetailCodeList = function (){
    const codes = [
        CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE,
        CommonUtil.ASSET_TYPE_GROUP_CODE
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

        ApprovalWriteAssetSelectModal.state.commonCodeList = {
            [CommonUtil.ASSET_TYPE_GROUP_CODE] : [
                CommonUtil.allDetailCode,
                ...data[CommonUtil.ASSET_TYPE_GROUP_CODE]
            ],
        }

        ApprovalWritePage.state.docTypeCodeId = data[CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE][0].id;
    });
}

$(document).ready(function() {
    ApprovalWritePage.getDetailCodeList();
    ApprovalWritePage.getUserInfo();
});