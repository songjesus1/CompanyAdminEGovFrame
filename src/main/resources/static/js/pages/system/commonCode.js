window.CommonCodePage = window.CommonCodePage || {};
window.CommonGroupCodeModal = window.CommonGroupCodeModal || {};
window.CommonDetailCodeAddModal = window.CommonDetailCodeAddModal || {};
window.CommonDetailCodeModifyModal = window.CommonDetailCodeModifyModal || {};

//페이지 상태
CommonCodePage.state = CommonUtil.createState({
    selectedGroupCodeId: 0,
    selectedGroupCodeName: "",
    selectedDetailCodeId: 0,
    isAddGroupCodeOpen: false, // 공통코드 그룹 추가 다이얼로그
    isAddDetailCodeOpen: false, // 상세코드 추가 다이얼로그
    isModifyDetailCodeOpen: false, //상세코드 수정 다이얼로그
    isDeleteDetailCodeOpen: false, //상세코드 삭제 다이얼로그
    groupCodeKeyword: '',
    groupCodeList: [],
    detailCodeList: []
});

//그룹코드 추가 다이얼로그 상태
CommonGroupCodeModal.state = CommonUtil.createState({
    groupCodeId: "",
    groupCodeName: "",
    comment: "",
    isValid: false
}, function(state, changedKey) {
    if (changedKey === 'groupCodeId' || changedKey === 'groupCodeName') {
        state.isValid = state.groupCodeId.trim() !== '' && state.groupCodeName.trim() !== '';
    }
});

//상세코드 추가 다이얼로그 상태
CommonDetailCodeAddModal.state = CommonUtil.createState({
    commonGroupCodeId: 0,
    commonGroupCodeName: "",
    detailCodeId: "",
    detailCodeName: "",
    sort: "",
    useYn: "Y",
    comment: "",
    isValid: false
}, function (state, changedKey){
    if (changedKey === 'detailCodeId' || changedKey === 'detailCodeName' || changedKey === 'sort') {
        state.isValid = state.detailCodeId.trim() !== ''
            && state.detailCodeName.trim() !== ''
            && state.sort.trim() !== ''
            && CommonUtil.isDigitsOnly(state.sort.trim());
    }
});

CommonDetailCodeModifyModal.state = CommonUtil.createState({
    id: 0,
    commonGroupCodeId: 0,
    commonGroupCodeName: "",
    detailCodeId: "",
    detailCodeName: "",
    sort: "",
    useYn: "Y",
    comment: "",
    isValid: false
}, function (state, changedKey){
    if (changedKey === 'detailCodeName' || changedKey === 'sort') {
        state.isValid = state.detailCodeName.trim() !== ''
            && state.sort.trim() !== ''
            && CommonUtil.isDigitsOnly(state.sort.trim());
    }
});

CommonCodePage.selectGroupCode = function(item) {
    if (!item) return;

    CommonCodePage.state.selectedGroupCodeId = item.id;
    CommonCodePage.state.selectedGroupCodeName = `${item.groupCodeId} (${item.groupCodeName})`;

    CommonCodePage.searchDetailCodeList();
};

CommonCodePage.selectDetailCode = function(item) {
    if (!item) return;

    CommonCodePage.state.selectedDetailCodeId = item.id;
};

//각 상태값 수정 함수들
CommonGroupCodeModal.handleInput = function(field, value) {
    CommonGroupCodeModal.state[field] = value;
};

CommonDetailCodeAddModal.handleInput = function(field, value) {
    CommonDetailCodeAddModal.state[field] = value;
};

CommonDetailCodeModifyModal.handleInput = function(field, value) {
    CommonDetailCodeModifyModal.state[field] = value;
};

CommonCodePage.handleInput = function(field, value) {
    CommonCodePage.state[field] = value;
};

//각 모달 여는 함수들
CommonCodePage.openAddGroupCodeModal = function (){
    CommonCodePage.state.isAddGroupCodeOpen = true;
}

CommonCodePage.closeAddGroupCodeModal = function (){
    CommonCodePage.state.isAddGroupCodeOpen = false;
}

CommonCodePage.openAddDetailCodeModal = function (){
    CommonDetailCodeAddModal.state.commonGroupCodeId = CommonCodePage.state.selectedGroupCodeId;
    CommonDetailCodeAddModal.state.commonGroupCodeName = CommonCodePage.state.selectedGroupCodeName;
    CommonCodePage.state.isAddDetailCodeOpen = true;
}

CommonCodePage.closeAddDetailCodeModal = function (){
    CommonCodePage.state.isAddDetailCodeOpen = false;
}

CommonCodePage.openModifyDetailCodeModal = function (){
    ApiClient.request({
        url: '/api/system/codes/detail-code-info',
        method: 'GET',
        data: {
            id: CommonCodePage.state.selectedDetailCodeId
        }
    }).done(function(res) {
        const detailCodeItem = res.data;
        Object.assign(CommonDetailCodeModifyModal.state, {
            id: CommonCodePage.state.selectedDetailCodeId,
            commonGroupCodeId: CommonCodePage.state.selectedGroupCodeId,
            commonGroupCodeName: `${detailCodeItem.groupCodeId} (${detailCodeItem.groupCodeName})`,
            detailCodeId: detailCodeItem.detailCodeId,
            detailCodeName: detailCodeItem.detailCodeName,
            sort: detailCodeItem.sort !== null && detailCodeItem.sort !== undefined ? String(detailCodeItem.sort) : "",
            useYn: detailCodeItem.useYn,
            comment: detailCodeItem.comment
        });
        CommonCodePage.state.isModifyDetailCodeOpen = true;
    });
}

CommonCodePage.closeModifyDetailCodeModal = function (){
    CommonCodePage.state.isModifyDetailCodeOpen = false;
}

CommonCodePage.openDeleteDetailCodeModal = function (){
    CommonCodePage.state.isDeleteDetailCodeOpen = true;
}

CommonCodePage.closeDeleteDetailCodeModal = function (){
    CommonCodePage.state.isDeleteDetailCodeOpen = false;
}

//그룹코드 리스트 검색
CommonCodePage.searchGroupCodeList = function() {
    ApiClient.request({
        url: '/api/system/codes/group-code-list',
        method: 'GET',
        data: {
            keyword: CommonCodePage.state.groupCodeKeyword
        }
    }).done(function(res) {
        CommonCodePage.state.groupCodeList = res.data;

        if (res.data && res.data.length > 0) {
            CommonCodePage.selectGroupCode(res.data[0]);
        } else {
            CommonCodePage.state.selectedGroupCodeId = 0;
        }
    });
};

//상세코드 리스트 검색
CommonCodePage.searchDetailCodeList = function(){
    ApiClient.request({
        url: '/api/system/codes/detail-code-list',
        method: 'GET',
        data: {
            commonGroupCodeId: CommonCodePage.state.selectedGroupCodeId
        }
    }).done(function(res) {
        CommonCodePage.state.detailCodeList = res.data;

        if (res.data && res.data.length > 0) {
            CommonCodePage.selectDetailCode(res.data[0]);
        } else {
            CommonCodePage.state.selectedDetailCodeId = 0;
        }
    });
}

//그룹코드 추가
CommonCodePage.addGroupCode = function (){
    ApiClient.request({
        url: '/api/system/codes/create-group-code',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(CommonGroupCodeModal.state),
    }).done(function(res) {
        CommonCodePage.closeAddGroupCodeModal();
        CommonCodePage.searchGroupCodeList();
    });
}

//상세코드 추가
CommonCodePage.addDetailCode = function (){
    ApiClient.request({
        url: '/api/system/codes/create-detail-code',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(CommonDetailCodeAddModal.state),
    }).done(function(res) {
        CommonCodePage.closeAddDetailCodeModal()
        CommonCodePage.searchDetailCodeList();
    });
}

//상세코드 수정
CommonCodePage.modifyDetailCode = function (){
    ApiClient.request({
        url: '/api/system/codes/update-detail-code',
        method: 'PATCH',
        contentType: 'application/json',
        data: JSON.stringify(CommonDetailCodeModifyModal.state),
    }).done(function(res) {
        CommonCodePage.closeModifyDetailCodeModal()
        CommonCodePage.searchDetailCodeList();
    });
}

//상세코드 삭제
CommonCodePage.deleteDetailCode = function (){
    ApiClient.request({
        url: `/api/system/codes/delete-detail-code/${CommonCodePage.state.selectedDetailCodeId}`,
        method: 'DELETE',
        contentType: 'application/json',
    }).done(function(res) {
        CommonCodePage.closeDeleteDetailCodeModal()
        CommonCodePage.searchDetailCodeList();
    });
}

$(document).ready(function() {
    CommonCodePage.searchGroupCodeList();
});