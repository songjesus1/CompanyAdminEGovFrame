window.AllAssetPage = window.AllAssetPage || {};

//페이지 상태
AllAssetPage.state = CommonUtil.createState({
    assetTypeCodeId: 0,
    assetStatusCodeId: 0,
    searchStartDate: "",
    searchEndDate: "",
    keyword: "",
    commonCodeList: { //공통코드 리스트
        [CommonUtil.ASSET_TYPE_GROUP_CODE] : [],
        [CommonUtil.ASSET_STATUS_GROUP_CODE]: [],
    }
});

//상태 변경 함수
AllAssetPage.handleInput = function(field, value) {
    AllAssetPage.state[field] = value;
};

//datepicker 상태 변경 함수
AllAssetPage.onDateChange = function (startDate, endDate){
    AllAssetPage.handleInput('searchStartDate', startDate);
    AllAssetPage.handleInput('searchEndDate', endDate);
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

//자산 분류,자산 상태 코드 리스트 가져오기
AllAssetPage.getDetailCodeList = function (){
    const codes = [
        CommonUtil.ASSET_TYPE_GROUP_CODE,
        CommonUtil.ASSET_STATUS_GROUP_CODE,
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
            [CommonUtil.ASSET_STATUS_GROUP_CODE]: [
                CommonUtil.allDetailCode,
                ...data[CommonUtil.ASSET_STATUS_GROUP_CODE]
            ]
        }
    });
}

$(document).ready(function() {
    AllAssetPage.getDetailCodeList();
});