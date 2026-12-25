window.MyAssetPage = window.MyAssetPage || {};

MyAssetPage.state = CommonUtil.createState({
    assetStat: {
        totalHavingAsset: "",
        recentPaymentDate: ""
    }
});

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

$(document).ready(function() {
    MyAssetPage.getAssetStat();
});