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
    selectedFile: null,
    isValid: false,
    commonCodeList: {
        [CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE] : [],
        [CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE] : [],
    }
}, function(state, changedKey) {
    if (changedKey === "title" || changedKey === "selectedAssetInfo") {
        state.isValid = state.title.trim() !== ''
            && state.selectedAssetInfo.length >= 1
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

ApprovalWritePage.initFromQueryParams = function() {
    const params = new URLSearchParams(window.location.search);
    const assetId = Number(params.get('assetId'));
    const docTypeCodeId =
        ApprovalWritePage.state.commonCodeList[CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE].filter(
            (detailCode) => detailCode.detailCodeId === params.get('docTypeCode')
        )[0].id;

    // 반납/수리 문서 종류 코드 세팅
    if (docTypeCodeId > 0) {
        ApprovalWritePage.state.docTypeCodeId = docTypeCodeId;
    }

    // 대상 자산 ID가 넘어왔다면 상세 정보 즉시 조회 및 세팅
    if (assetId > 0) {
        ApprovalWriteAssetSelectModal.state.selectedAssetId = assetId;
        ApprovalWritePage.getAssetDetail();
    }
};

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

    //문서 종류 변경 시 대상 자산 초기화
    ApprovalWritePage.state.selectedAssetInfo = [];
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

// 파일 선택 관련 함수
ApprovalWritePage.handleFileChange = function(input) {
    if (!input.files || input.files.length === 0) return;

    ApprovalWritePage.state.selectedFile = input.files[0];

    // 동일한 파일을 삭제 후 다시 선택할 때도 onchange가 동작하도록 input 값 초기화
    input.value = '';
};

ApprovalWritePage.removeFile = function() {
    ApprovalWritePage.state.selectedFile = null;
    $('#attachFileInput').val(''); // input[type=file] 초기화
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

        ApprovalWritePage.initFromQueryParams();
    });
}

//기안문 등록하기
ApprovalWritePage.createProposal = function (){
    const formData = new FormData();

    // JSON 데이터를 application/json 타입의 Blob으로 감싸서 'data' 파트에 추가
    const jsonPayload = JSON.stringify({
        docTypeCodeId: ApprovalWritePage.state.docTypeCodeId,
        title: ApprovalWritePage.state.title,
        assetId: ApprovalWritePage.state.selectedAssetInfo[0].id,
        targetCompletionDt: ApprovalWritePage.state.targetCompletionDt,
        reason: ApprovalWritePage.state.reason,
        comment: ApprovalWritePage.state.comment
    });
    formData.append('data', new Blob([jsonPayload], { type: 'application/json' }));

    // 첨부파일이 있을 때만 'files' 파트에 추가
    if (ApprovalWritePage.state.selectedFile) {
        formData.append('files', ApprovalWritePage.state.selectedFile);
    }

    // multipart/form-data로 전송 (processData: false, contentType: false 필수)
    ApiClient.request({
        url: '/api/approval/proposal-write/create-proposal',
        method: 'POST',
        data: formData,
        processData: false,
        contentType: false
    }).done(function(res) {
        location.href = '/dashboard';
    });
}

$(document).ready(function() {
    ApprovalWritePage.getDetailCodeList();
    ApprovalWritePage.getUserInfo();
});