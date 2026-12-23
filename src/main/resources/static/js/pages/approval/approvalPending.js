window.ApprovalPendingPage = window.ApprovalPendingPage || {};

ApprovalPendingPage.state = CommonUtil.createState({
    targetApprovalPendingId: 0,
    isRejectModalOpen: false, //반려 다이얼로그 상태
    isApprovalModalOpen: false, //승인 다이얼로그 상태
    approvalPendingDetail: {
        id: 0,
        docNumber: "",
        createdAt: "",
        proposalAdminUserName: "",
        proposalAdminDepartment: "",
        proposalAdminJobGrade: "",
        title: "",
        reason: "",
        targetCompletionDt: "",
        comment: "",
        assetType: "",
        assetModelName: "",
        assetSerialNumber: "",
        assetNumber: "",
        fileName: "",
        fileSize: 0,
        fileDownloadUrl: ""
    },
    docTypeCodeId: 0,
    createdStartAt: CommonUtil.getTodayStr(),
    createdEndAt: CommonUtil.getTodayStr(),
    keyword: "",
    approvalPendingList: [],
    selectedPendingIds: [], //선택된 결재 대기함 리스트
    isMenuButtonDisable: true,
    pagination: { //페이지네이션
        page: 1,
        totalPages: 1
    },
    commonCodeList: {
        [CommonUtil.PROPOSAL_DOCUMENT_TYPE_GROUP_CODE] : [],
    }
}, function(state, changedKey) {
    if (changedKey === "selectedPendingIds") {
        state.isMenuButtonDisable = state.selectedPendingIds.length !== 0;
    }
});

//각 모달 여는 함수들
ApprovalPendingPage.openApprovalPendingDetailModal = function (option){
    ApprovalPendingPage.state.targetApprovalPendingId = option.id;

    ApprovalPendingPage.getPendingDetail();
}

ApprovalPendingPage.closeApprovalPendingDetailModal = function (){
    ApprovalPendingPage.state.targetApprovalPendingId = 0;
}

ApprovalPendingPage.openRejectModal = function (){
    ApprovalPendingPage.state.isRejectModalOpen = true;
}

ApprovalPendingPage.closeRejectModal = function (){
    ApprovalPendingPage.state.isRejectModalOpen = false;
}

ApprovalPendingPage.openApprovalModal = function (){
    ApprovalPendingPage.state.isApprovalModalOpen = true;
}

ApprovalPendingPage.closeApprovalModal = function (){
    ApprovalPendingPage.state.isApprovalModalOpen = false;
}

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

//파일 다운로드
ApprovalPendingPage.downloadAttachFile = function(el) {
    const $el = $(el);
    const fileUrl = $el.attr('data-file-url');
    const fileName = $el.find('.cmm-file-download__name').text().trim();

    if (!fileUrl) return;

    fetch(fileUrl)
        .then(function(response) {
            if (!response.ok) throw new Error('파일을 불러오지 못했습니다.');
            return response.blob();
        })
        .then(function(blob) {
            const blobUrl = window.URL.createObjectURL(blob);
            const a = document.createElement('a');
            a.href = blobUrl;
            a.download = fileName || 'download';
            document.body.appendChild(a);
            a.click();
            document.body.removeChild(a);
            window.URL.revokeObjectURL(blobUrl); // 메모리 해제
        })
        .catch(function(err) {
            console.error('파일 다운로드 실패:', err);
            alert('파일 다운로드 중 오류가 발생했습니다.');
        });
};

//api 목록

//결재 문서 상세 정보 가져오기
ApprovalPendingPage.getPendingDetail = function (){
    ApiClient.request({
        url: '/api/approval/pending/get-pending-detail',
        method: 'GET',
        data: {
            id: ApprovalPendingPage.state.targetApprovalPendingId
        }
    }).done(function(res) {
        ApprovalPendingPage.state.approvalPendingDetail = res.data;
    });
}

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

        ApprovalPendingPage.state.selectedPendingIds = [];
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

//결재 문서 반려하기(단일)
ApprovalPendingPage.rejectPendingDocForSingle = function (){
    ApiClient.request({
        url: '/api/approval/pending/reject',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            proposalIds: [ApprovalPendingPage.state.targetApprovalPendingId]
        }),
    }).done(function(res) {
        ApprovalPendingPage.getPendingList();
        ApprovalPendingPage.closeApprovalPendingDetailModal();
    });
}

//결재 문서 승인하기(단일)
ApprovalPendingPage.approvalPendingDocForSingle = function (){
    ApiClient.request({
        url: '/api/approval/pending/approval',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            proposalIds: [ApprovalPendingPage.state.targetApprovalPendingId]
        }),
    }).done(function(res) {
        ApprovalPendingPage.getPendingList();
        ApprovalPendingPage.closeApprovalPendingDetailModal();
    });
}

//결재 문서 반려하기(배열)
ApprovalPendingPage.rejectPendingDocForList = function (){
    ApiClient.request({
        url: '/api/approval/pending/reject',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            proposalIds: ApprovalPendingPage.state.selectedPendingIds
        }),
    }).done(function(res) {
        ApprovalPendingPage.getPendingList();
        ApprovalPendingPage.closeRejectModal();
    });
}

//결재 문서 승인하기(배열)
ApprovalPendingPage.approvalPendingDocForList = function (){
    ApiClient.request({
        url: '/api/approval/pending/approval',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            proposalIds: ApprovalPendingPage.state.selectedPendingIds
        }),
    }).done(function(res) {
        ApprovalPendingPage.getPendingList();
        ApprovalPendingPage.closeApprovalModal();
    });
}

$(document).ready(function() {
    ApprovalPendingPage.getDetailCodeList();
    ApprovalPendingPage.getPendingList();
});