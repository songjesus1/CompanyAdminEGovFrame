window.AllAssetPage = window.AllAssetPage || {};
window.AssetCreateModal = window.AssetCreateModal || {};
window.AssetModifyModal = window.AssetModifyModal || {};

//페이지 상태
AllAssetPage.state = CommonUtil.createState({
    isUpdateStatusOpen: false, //자산 상태 변경 팝업
    isCreateAssetOpen: false, //자산 등록 팝업
    deleteTargetAssetId: 0, //자산 삭제할 대상 및 팝업 상태
    modifyTargetAssetId: 0, //자산 수정할 대상 및 팝업 상태
    errorModalText: "",
    assetTypeCodeId: 0,
    assetStatusCodeId: 0,
    updateTargetAssetStatusCodeId: 0, //일괄 상태 업데이트 선택 id
    searchStartDate: CommonUtil.getTodayStr(),
    searchEndDate: CommonUtil.getTodayStr(),
    keyword: "",
    assetList: [], //자산 리스트
    selectedAssetIds: [], //선택된 자산 리스트
    isAssetIdSelectDisable: true, //항목 상태 변경 버튼 활성화
    assetPagination: { //자산 페이지네이션
        page: 1,
        totalPages: 1
    },
    commonCodeList: { //공통코드 리스트
        [CommonUtil.ASSET_TYPE_GROUP_CODE] : [],
        [CommonUtil.ASSET_STATUS_GROUP_CODE]: [],
    },
    updateTargetAssetStatusCodeList: []
}, function (state, changedKey){
    if (changedKey === "selectedAssetIds") {
        state.isAssetIdSelectDisable = state.selectedAssetIds.length !== 0;
    }
});

//신규 자산 등록 모달 상태
AssetCreateModal.state = CommonUtil.createState({
    typeCodeId: 0,
    modelName: "",
    manufacturer: "",
    serialNumber: "",
    introductionDt: CommonUtil.getTodayStr(),
    price: "",
    statusCodeId: 0,
    storeName: "",
    warrantyPeriodCodeId: 0,
    managerKeyword: "",
    managerId: 0,
    comment: "",
    managerAdminList: [],
    assetCreateModalCodeList: {
        [CommonUtil.ASSET_TYPE_GROUP_CODE] : [],
        [CommonUtil.ASSET_STATUS_GROUP_CODE]: [],
        [CommonUtil.WARRANTY_PERIOD_GROUP_CODE]: [],
    },
    isValid: false,
    isPriceValid: false,
    isPriceError: false,
}, function(state, changedKey) {
    if (changedKey === "price") {
        const trimmed = state.price.trim();
        state.isPriceValid = trimmed !== '' && Number(trimmed) >= 1000;
        state.isPriceError = trimmed !== '' && !state.isPriceValid;
    }

    if (changedKey === "typeCodeId" || changedKey === "modelName" || changedKey === "manufacturer"
        || changedKey === "serialNumber" || changedKey === "introductionDt" || changedKey === "price"
        || changedKey === "statusCodeId" || changedKey === "storeName" || changedKey === "warrantyPeriodCodeId"
        || changedKey === "managerId") {
        state.isValid = state.typeCodeId >= 1
            && state.modelName.trim() !== ''
            && state.manufacturer.trim() !== ''
            && state.serialNumber.trim() !== ''
            && state.introductionDt.trim() !== ''
            && state.isPriceValid
            && state.statusCodeId >= 1
            && state.storeName.trim() !== ''
            && state.warrantyPeriodCodeId >= 1
            && state.managerId >= 1;
    }
});

//자산 수정 모달 상태
AssetModifyModal.state = CommonUtil.createState({
    assetInfo: {
        id: 0,
        typeCodeId: 0,
        modelName: "",
        manufacturer: "",
        serialNumber: "",
        introductionDt: "",
        price: "",
        statusCodeId: 0,
        storeName: "",
        warrantyPeriodCodeId: 0,
        currentUser: "",
        comment: ""
    },
    assetModifyModalCodeList: {
        [CommonUtil.ASSET_TYPE_GROUP_CODE] : [],
        [CommonUtil.ASSET_STATUS_GROUP_CODE]: [],
        [CommonUtil.WARRANTY_PERIOD_GROUP_CODE]: [],
    },
    isValid: false,
    isPriceValid: false,
    isPriceError: false,
}, function(state, changedKey) {
    if (changedKey === "assetInfo") {
        const assetInfo = state.assetInfo;

        const trimmed = assetInfo.price.trim();
        state.isPriceValid = trimmed !== '' && Number(trimmed) >= 1000;
        state.isPriceError = trimmed !== '' && !state.isPriceValid;

        state.isValid = assetInfo.modelName.trim() !== ''
            && assetInfo.manufacturer.trim() !== ''
            && state.isPriceValid
            && assetInfo.storeName.trim() !== ''
            && assetInfo.warrantyPeriodCodeId >= 1;
    }
});

//각 모달 여는 함수들
AllAssetPage.openUpdateStatusModal = function (){
    AllAssetPage.state.isUpdateStatusOpen = true;
}

AllAssetPage.closeUpdateStatusModal = function (){
    AllAssetPage.state.isUpdateStatusOpen = false;
}

AllAssetPage.openDeleteAssetModal = function (option){
    AllAssetPage.state.deleteTargetAssetId = option.id;
}

AllAssetPage.closeDeleteAssetModal = function (){
    AllAssetPage.state.deleteTargetAssetId = 0;
}

AllAssetPage.openModifyAssetModal = function (option){
    AllAssetPage.state.modifyTargetAssetId = option.id;

    AllAssetPage.getAssetDetail();
}

AllAssetPage.closeModifyAssetModal = function (){
    AllAssetPage.state.modifyTargetAssetId = 0;
}

AllAssetPage.openCreateAssetModal = function (){
    AllAssetPage.state.isCreateAssetOpen = true;

    AllAssetPage.getManagerAdminList();
}

AllAssetPage.closeCreateAssetModal = function (){
    AllAssetPage.state.isCreateAssetOpen = false;
}

AllAssetPage.closeErrorModal = function (){
    AllAssetPage.state.errorModalText = "";
}

//상태 변경 함수
AllAssetPage.handleInput = function(field, value) {
    AllAssetPage.state[field] = value;
};

AssetCreateModal.handleInput = function(field, value) {
    AssetCreateModal.state[field] = value;
};

AssetModifyModal.handleInput = function(field, value) {
    AssetModifyModal.state[field] = value;
};

AssetModifyModal.handleInputAssetInfo = function(field, value) {
    AssetModifyModal.state.assetInfo = {
        ...AssetModifyModal.state.assetInfo,
        [field]: value
    }
};

//datepicker 상태 변경 함수
AllAssetPage.onDateChange = function (startDate, endDate){
    AllAssetPage.handleInput('searchStartDate', startDate);
    AllAssetPage.handleInput('searchEndDate', endDate);
}

AssetCreateModal.onDateChange = function (startDate){
    AssetCreateModal.handleInput('introductionDt', startDate);
}

//selector 상태 변경 함수
AllAssetPage.onKeywordSelect = function(field, option) {
    if (!option) return;

    AllAssetPage.handleInput(field, option.id);
};

AllAssetPage.onSelectAssetType = function(option) {
    AllAssetPage.onKeywordSelect('assetTypeCodeId', option);
};

AllAssetPage.onSelectAssetStatus = function(option) {
    AllAssetPage.onKeywordSelect('assetStatusCodeId', option);
};

AllAssetPage.onSelectUpdateTargetAssetStatus = function(option) {
    AllAssetPage.handleInput('updateTargetAssetStatusCodeId', option.id);
};

//신규 자산 등록 모달 상태 selector 업데이트
AssetCreateModal.onSelectAssetType = function(option) {
    AssetCreateModal.handleInput('typeCodeId', option.id);
};

AssetCreateModal.onSelectAssetStatus = function(option) {
    AssetCreateModal.handleInput('statusCodeId', option.id);
};

AssetCreateModal.onSelectWarrantyPeriod = function(option) {
    AssetCreateModal.handleInput('warrantyPeriodCodeId', option.id);
};

AssetCreateModal.onSelectManager = function(option) {
    AssetCreateModal.handleInput('managerId', option.id);
};

//자산 수정 모달 상태 selector 업데이트
AssetModifyModal.onSelectWarrantyPeriod = function(option) {
    AssetModifyModal.handleInputAssetInfo('warrantyPeriodCodeId', option.id);
};

//자산 리스트 - 페이지네이션 함수
AllAssetPage.changePage = function(nextPage) {
    AllAssetPage.state.assetPagination = {
        ...AllAssetPage.state.assetPagination,
        page: nextPage
    }

    AllAssetPage.getAssetList();
};

//checkbox 상태 업데이트
AllAssetPage.toggleSelectedAssetIds = function(item) {
    if (!item) return;

    const currentIds = AllAssetPage.state.selectedAssetIds || [];
    const exists = currentIds.indexOf(item.id) !== -1;

    const nextIds = exists
        ? currentIds.filter(id => id !== item.id)
        : [...currentIds, item.id];

    AllAssetPage.state.selectedAssetIds = nextIds;
};

//api 리스트

//자산 리스트 가져오기
AllAssetPage.getAssetList = function (){
    ApiClient.request({
        url: '/api/asset/manager/list',
        method: 'GET',
        data: {
            typeCodeId: AllAssetPage.state.assetTypeCodeId,
            statusCodeId: AllAssetPage.state.assetStatusCodeId,
            introductionStartDt: AllAssetPage.state.searchStartDate,
            introductionEndDt: AllAssetPage.state.searchEndDate,
            keyword: AllAssetPage.state.keyword,
            pageAbleYn: 'Y',
            page: AllAssetPage.state.assetPagination.page
        }
    }).done(function(res) {
        const list = (res.data.content || []).map(item => ({
            ...item,
            isSelectable: item.assetStatusCode !== CommonUtil.ASSET_STATUS_USING
        }));

        AllAssetPage.state.assetList = list;
        AllAssetPage.state.assetPagination = {
            page: res.data.page,
            totalPages: res.data.totalPages
        }

        //체크박스 상태 초기화
        AllAssetPage.state.selectedAssetIds = [];
    });
}

//엑셀 다운로드
AllAssetPage.assetListExcelDownload = function (pageAbleYn){
    ApiClient.request({
        url: '/api/asset/manager/list',
        method: 'GET',
        data: {
            typeCodeId: AllAssetPage.state.assetTypeCodeId,
            statusCodeId: AllAssetPage.state.assetStatusCodeId,
            introductionStartDt: AllAssetPage.state.searchStartDate,
            introductionEndDt: AllAssetPage.state.searchEndDate,
            keyword: AllAssetPage.state.keyword,
            pageAbleYn: pageAbleYn,
            page: AllAssetPage.state.assetPagination.page
        }
    }).done(function(res) {
        const list = (res.data && res.data.content) ? res.data.content : [];

        if (list.length === 0) {
            AllAssetPage.state.errorModalText = '다운로드할 자산 데이터가 없습니다.';
            return;
        }

        // 엑셀 컬럼(한글 헤더)에 맞게 데이터 매핑
        const excelData = list.map(function(item) {
            return {
                '자산 번호': item.assetNumber || '',
                '분류': item.assetType || '',
                '모델명': item.modelName || '',
                '현재 사용자': item.currentUser || '',
                '구매일': item.introductionDt || '',
                '상태': item.assetStatus || ''
            };
        });

        // 워크시트 및 워크북 생성 (SheetJS 사용)
        const worksheet = XLSX.utils.json_to_sheet(excelData);
        const workbook = XLSX.utils.book_new();
        XLSX.utils.book_append_sheet(workbook, worksheet, '자산목록');

        // 열 너비 자동 맞춤 (글자 잘림 방지)
        worksheet['!cols'] = [
            { wch: 18 }, // 자산 번호
            { wch: 15 }, // 분류
            { wch: 25 }, // 모델명
            { wch: 20 }, // 현재 사용자
            { wch: 15 }, // 구매일
            { wch: 12 }  // 상태
        ];

        // 파일명 생성 및 다운로드 실행
        const today = CommonUtil.getTodayStr ? CommonUtil.getTodayStr() : new Date().toISOString().slice(0, 10);
        const suffix = pageAbleYn === 'Y' ? `_${AllAssetPage.state.assetPagination.page}페이지` : '_전체';
        const fileName = `자산목록${suffix}_${today}.xlsx`;

        XLSX.writeFile(workbook, fileName);
    });
}

//자산 분류,자산 상태 코드 리스트 가져오기
AllAssetPage.getDetailCodeList = function (){
    const codes = [
        CommonUtil.ASSET_TYPE_GROUP_CODE,
        CommonUtil.ASSET_STATUS_GROUP_CODE,
        CommonUtil.WARRANTY_PERIOD_GROUP_CODE
    ].join(',');

    ApiClient.request({
        url: '/api/common/using-detail-code-list',
        method: 'GET',
        data: {
            groupCodeIds: codes
        }
    }).done(function(res) {
        const data = res.data;

        AllAssetPage.state.commonCodeList = {
            [CommonUtil.ASSET_TYPE_GROUP_CODE] : [
                CommonUtil.allDetailCode,
                ...data[CommonUtil.ASSET_TYPE_GROUP_CODE]
            ],
            [CommonUtil.ASSET_STATUS_GROUP_CODE] : [
                CommonUtil.allDetailCode,
                ...data[CommonUtil.ASSET_STATUS_GROUP_CODE]
            ]
        }
        AllAssetPage.state.updateTargetAssetStatusCodeList =
            data[CommonUtil.ASSET_STATUS_GROUP_CODE].filter(
                (item) => item.detailCodeId !== CommonUtil.ASSET_STATUS_USING
            );
        //일괄 상태 업데이트는 기본값으로 첫번째 id 적용시키기
        const updateTargetAssetStatusCodeList = AllAssetPage.state.updateTargetAssetStatusCodeList;
        if (updateTargetAssetStatusCodeList && updateTargetAssetStatusCodeList.length > 0) {
            AllAssetPage.onSelectUpdateTargetAssetStatus(updateTargetAssetStatusCodeList[0]);
        } else {
            AllAssetPage.state.updateTargetAssetStatusCodeId = 0;
        }

        AssetCreateModal.state.assetCreateModalCodeList = {
            [CommonUtil.ASSET_TYPE_GROUP_CODE] : data[CommonUtil.ASSET_TYPE_GROUP_CODE],
            [CommonUtil.WARRANTY_PERIOD_GROUP_CODE]: data[CommonUtil.WARRANTY_PERIOD_GROUP_CODE],
            [CommonUtil.ASSET_STATUS_GROUP_CODE]: updateTargetAssetStatusCodeList,
        };
        AssetModifyModal.state.assetModifyModalCodeList = data;
        //신규 자산 등록-selector 상태 첫 코드로 맞추기
        AssetCreateModal.state.typeCodeId = data[CommonUtil.ASSET_TYPE_GROUP_CODE][0].id;
        AssetCreateModal.state.warrantyPeriodCodeId = data[CommonUtil.WARRANTY_PERIOD_GROUP_CODE][0].id;
        AssetCreateModal.state.statusCodeId = updateTargetAssetStatusCodeList[0].id;
    });
}

//일괄 상태 변경 api
AllAssetPage.updateAssetStatus = function (){
    ApiClient.request({
        url: '/api/asset/manager/update-asset-status',
        method: 'PATCH',
        contentType: 'application/json',
        data: JSON.stringify({
            assetIds: AllAssetPage.state.selectedAssetIds,
            statusCodeId: AllAssetPage.state.updateTargetAssetStatusCodeId
        }),
    }).done(function(res) {
        AllAssetPage.getAssetList();
        AllAssetPage.closeUpdateStatusModal();
    });
}

//신규 자산 등록 api
AllAssetPage.createAsset = function (){
    ApiClient.request({
        url: '/api/asset/manager/create-asset',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            typeCodeId: AssetCreateModal.state.typeCodeId,
            modelName: AssetCreateModal.state.modelName,
            manufacturer: AssetCreateModal.state.manufacturer,
            serialNumber: AssetCreateModal.state.serialNumber,
            introductionDt: AssetCreateModal.state.introductionDt,
            price: AssetCreateModal.state.price,
            statusCodeId: AssetCreateModal.state.statusCodeId,
            storeName: AssetCreateModal.state.storeName,
            warrantyPeriodCodeId: AssetCreateModal.state.warrantyPeriodCodeId,
            managerId: AssetCreateModal.state.managerId,
            comment: AssetCreateModal.state.comment
        }),
    }).done(function(res) {
        AllAssetPage.getAssetList();
        AllAssetPage.closeCreateAssetModal();
    });
}

//자산 수정 api
AllAssetPage.updateAsset = function (){
    ApiClient.request({
        url: '/api/asset/manager/update-asset',
        method: 'PATCH',
        contentType: 'application/json',
        data: JSON.stringify(AssetModifyModal.state.assetInfo),
    }).done(function(res) {
        AllAssetPage.getAssetList();
        AllAssetPage.closeModifyAssetModal();
    });
}

//자산 삭제 api
AllAssetPage.deleteAsset = function (){
    ApiClient.request({
        url: `/api/asset/manager/delete-asset/${AllAssetPage.state.deleteTargetAssetId}`,
        method: 'DELETE',
        contentType: 'application/json',
    }).done(function(res) {
        AllAssetPage.getAssetList();
        AllAssetPage.closeDeleteAssetModal();
    });
}

//담당자 리스트 가져오기 api
AllAssetPage.getManagerAdminList = function (){
    ApiClient.request({
        url: '/api/asset/manager/manager-admin-list',
        method: 'GET',
        data: {
            keyword: AssetCreateModal.state.managerKeyword
        }
    }).done(function(res) {
        AssetCreateModal.state.managerAdminList = res.data;
    });
}

//자산 상세정보 가져오기 api
AllAssetPage.getAssetDetail = function (){
    ApiClient.request({
        url: '/api/asset/manager/detail',
        method: 'GET',
        data: {
            id: AllAssetPage.state.modifyTargetAssetId
        }
    }).done(function(res) {
        AssetModifyModal.state.assetInfo = {
            ...res.data,
            price: String(res.data.price)
        }
    });
}

$(document).ready(function() {
    AllAssetPage.getDetailCodeList();
    AllAssetPage.getAssetList();
});