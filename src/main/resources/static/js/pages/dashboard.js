window.DashboardPage = window.DashboardPage || {};

DashboardPage.state = CommonUtil.createState({
    stat: {
        pendingProposalCount: '',
        pendingMyProposalCount: '',
        myRetentionAssetCount: '',
        repairOrReturnPlannedCount: ''
    },
    proposalList: []
});

$(document).ready(function() {
    ApiClient.request({
        url: '/api/common/dashboard-stat',
        method: 'GET'
    }).done(function(res) {
        DashboardPage.state.stat = res.data;
    });
});

$(document).ready(function() {
    // 최근 기안 목록 조회
    ApiClient.request({
        url: '/api/common/dashboard-recent-proposal-list',
        method: 'GET'
    }).done(function(res) {
        DashboardPage.state.proposalList = res.data;
    });
});