window.CommonCodePage = window.CommonCodePage || {};
window.CommonGroupCodeModal = window.CommonGroupCodeModal || {};

//페이지 상태
CommonCodePage.state = CommonUtil.createState({
    selectedId: 0,
    isAddGroupCodeOpen: false, // 공통코드 그룹 추가 다이얼로그
    groupCodeKeyword: '',
    groupCodeList: []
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

CommonCodePage.selectGroupCode = function(item) {
    if (!item) return;

    CommonCodePage.state.selectedId = item.id;

    // 선택 시 실행할 후속 로직
};

CommonGroupCodeModal.handleInput = function(field, value) {
    CommonGroupCodeModal.state[field] = value;
};

CommonCodePage.openAddGroupCodeModal = function (){
    CommonCodePage.state.isAddGroupCodeOpen = true;
}

CommonCodePage.closeAddGroupCodeModal = function (){
    CommonCodePage.state.isAddGroupCodeOpen = false;
}

CommonCodePage.handleInput = function(field, value) {
    CommonCodePage.state[field] = value;
};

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
            CommonCodePage.state.selectedId = '';
        }
    });
};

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

$(document).ready(function() {
    CommonCodePage.searchGroupCodeList();
});