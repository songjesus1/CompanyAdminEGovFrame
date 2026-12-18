window.AdminManagePage = window.AdminManagePage || {};

//페이지 상태
AdminManagePage.state = CommonUtil.createState({
    selectedAdminId: 0,
    adminKeyword: '',
    adminList: [],
    adminPagination: {
        page: 1,
        totalPages: 1
    }
});

//상태 변경 함수
AdminManagePage.handleInput = function(field, value) {
    AdminManagePage.state[field] = value;
};

//사원 리스트 - 사원 선택 함수
AdminManagePage.selectAdmin = function(item) {
    if (!item) return;

    AdminManagePage.state.selectedAdminId = item.id;
};

//사원 리스트 - 페이지네이션 함수
AdminManagePage.changePage = function(nextPage) {
    AdminManagePage.state.adminPagination = {
        ...AdminManagePage.state.adminPagination,
        page: nextPage
    }

    AdminManagePage.searchAdminList();
};

//api 목록

//사원 리스트 검색 api
AdminManagePage.searchAdminList = function() {
    ApiClient.request({
        url: '/api/system/users/get-admin-list',
        method: 'GET',
        data: {
            keyword: AdminManagePage.state.adminKeyword,
            page: AdminManagePage.state.adminPagination.page
        }
    }).done(function(res) {
        const adminList = res.data.content;
        AdminManagePage.state.adminList = adminList;
        AdminManagePage.state.adminPagination = {
            page: res.data.page,
            totalPages: res.data.totalPages
        }

        if (adminList && adminList.length > 0) {
            AdminManagePage.selectAdmin(adminList[0]);
        } else {
            AdminManagePage.state.selectedAdminId = 0;
        }
    });
};

$(document).ready(function() {
    AdminManagePage.searchAdminList();
});