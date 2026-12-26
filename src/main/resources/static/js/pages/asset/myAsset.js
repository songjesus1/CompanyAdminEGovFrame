window.MyAssetPage = window.MyAssetPage || {};

MyAssetPage.state = CommonUtil.createState({
    selectedAssetId: 0,
    assetStat: {
        totalHavingAsset: "",
        recentPaymentDate: ""
    },
    assetList: [],
    assetPagination: {
        page: 1,
        totalPages: 1
    }
});

//자산 리스트 - 페이지네이션 함수
MyAssetPage.changePage = function(nextPage) {
    MyAssetPage.state.assetPagination = {
        ...MyAssetPage.state.assetPagination,
        page: nextPage
    }

    MyAssetPage.getAssetList();
};

//자산 리스트 - 자산 선택 함수
MyAssetPage.selectAsset = function(item) {
    if (!item) return;

    MyAssetPage.state.selectedAssetId = item.id;
};

//반납 신청 버튼
MyAssetPage.goToReturnWrite = function() {
    MyAssetPage.goToProposalWrite(CommonUtil.ASSET_RETURN_CODE);
}

//수리 신청 버튼
MyAssetPage.goToRepairWrite = function() {
    MyAssetPage.goToProposalWrite(CommonUtil.ASSET_REPAIR_CODE);
}

MyAssetPage.goToProposalWrite = function (docTypeCode){
    const assetId = MyAssetPage.state.selectedAssetId;
    location.href = `/approval/write?assetId=${assetId}&docTypeCode=${docTypeCode}`;
}

//api 목록

//보유 자산 통계
MyAssetPage.getAssetStat = function (){
    ApiClient.request({
        url: '/api/asset/retention/stat',
        method: 'GET',
        data: {}
    }).done(function(res) {
        MyAssetPage.state.assetStat = {
            ...res.data,
            totalHavingAsset: res.data.totalHavingAsset + " 건"
        }
    });
}

//보유 자산 리스트
MyAssetPage.getAssetList = function (){
    ApiClient.request({
        url: '/api/asset/retention/list',
        method: 'GET',
        data: {
            page: MyAssetPage.state.assetPagination.page
        }
    }).done(function(res) {
        const list = res.data.content;
        MyAssetPage.state.assetList = list;
        MyAssetPage.state.assetPagination = {
            page: res.data.page,
            totalPages: res.data.totalPages
        }

        if (list && list.length > 0) {
            MyAssetPage.selectAsset(list[0]);
        } else {
            MyAssetPage.state.selectedAssetId = 0;
        }
    });
}

$(document).ready(function() {
    MyAssetPage.getAssetStat();
    MyAssetPage.getAssetList();
});