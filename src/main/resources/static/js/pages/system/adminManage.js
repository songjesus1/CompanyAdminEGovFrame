window.AdminManagePage = window.AdminManagePage || {};
window.AdminAddModal = window.AdminAddModal || {};

//페이지 상태
AdminManagePage.state = CommonUtil.createState({
    isAddAdminOpen: false,
    selectedAdminId: 0, //선택된 관리자 id
    adminKeyword: '', // 사원 검색 키워드
    adminList: [], //사원 리스트
    adminPagination: { //사원 페이지네이션
        page: 1,
        totalPages: 1
    },
    adminDetail: { //사원 상세
        userNumber: "",
        name: "",
        departmentCodeId: 0,
        jobGradeCodeId: 0,
        authGroupCodeId: 0,
        useYn: "Y",
        detailAuthCodeIds: []
    },
    commonCodeList: { //공통코드 리스트
        [CommonUtil.DEPARTMENT_GROUP_CODE] : [],
        [CommonUtil.JOB_GRADE_GROUP_CODE]: [],
        [CommonUtil.AUTH_GROUP_GROUP_CODE]: [],
        [CommonUtil.DETAIL_AUTH_GROUP_CODE]: []
    }
});

AdminAddModal.state = CommonUtil.createState({
    isDuplicateCheck: false,
    userNumber: "",
    name: "",
    password: "",
    passwordCheck: "",
    useYn: "Y",
    departmentCodeId: 0,
    jobGradeCodeId: 0,
    authGroupCodeId: 0,
    isValid: false
}, function(state, changedKey) {
    if (changedKey !== "isValid") {
        state.isValid = state.userNumber.trim() !== ''
                        && state.isDuplicateCheck
                        && state.name.trim() !== ''
                        && state.password.trim() !== ''
                        && state.password === state.passwordCheck
                        && state.departmentCodeId >= 1
                        && state.jobGradeCodeId >= 1
                        && state.authGroupCodeId >= 1
    }

    if(changedKey === "userNumber"){
        state.isDuplicateCheck = false;
    }
});

//각 모달 여는 함수들
AdminManagePage.openAddAdminModal = function (){
    AdminManagePage.state.isAddAdminOpen = true;
}

AdminManagePage.closeAddAdminModal = function (){
    AdminManagePage.state.isAddAdminOpen = false;
}

//상태 변경 함수
AdminManagePage.handleInput = function(field, value) {
    AdminManagePage.state[field] = value;
};

AdminAddModal.handleInput = function(field, value) {
    AdminAddModal.state[field] = value;
};

//사원 상세정보 변경 함수
AdminManagePage.handleAdminDetailInput = function (field, value){
    AdminManagePage.state.adminDetail = {
        ...AdminManagePage.state.adminDetail,
        [field]: value
    };
};

//사원 상세 정보 selector 선택 시
AdminManagePage.onAdminDetailInfoSelect = function(field, option) {
    if (!option) return;

    AdminManagePage.state.adminDetail = {
        ...AdminManagePage.state.adminDetail,
        [field]: option.id
    };
};

// 각 셀렉터의 onSelect에서 호출될 핸들러 (option 객체만 받아서 field명과 함께 전달)
AdminManagePage.onSelectDepartment = function(option) {
    AdminManagePage.onAdminDetailInfoSelect('departmentCodeId', option);
};

AdminManagePage.onSelectJobGrade = function(option) {
    AdminManagePage.onAdminDetailInfoSelect('jobGradeCodeId', option);
};

AdminManagePage.onSelectAuthGroup = function(option) {
    AdminManagePage.onAdminDetailInfoSelect('authGroupCodeId', option);
};

AdminAddModal.onSelectDepartment = function(option) {
    AdminAddModal.handleInput('departmentCodeId', option.id);
};

AdminAddModal.onSelectJobGrade = function(option) {
    AdminAddModal.handleInput('jobGradeCodeId', option.id);
};

AdminAddModal.onSelectAuthGroup = function(option) {
    AdminAddModal.handleInput('authGroupCodeId', option.id);
};

//사원 리스트 - 사원 선택 함수
AdminManagePage.selectAdmin = function(item) {
    if (!item) return;

    AdminManagePage.state.selectedAdminId = item.id;

    AdminManagePage.getAdminDetail();
};

//사원 리스트 - 페이지네이션 함수
AdminManagePage.changePage = function(nextPage) {
    AdminManagePage.state.adminPagination = {
        ...AdminManagePage.state.adminPagination,
        page: nextPage
    }

    AdminManagePage.searchAdminList();
};

//세부 권한 선택 함수
AdminManagePage.toggleDetailAuth = function(item) {
    if (!item) return;

    const currentIds = AdminManagePage.state.adminDetail.detailAuthCodeIds || [];
    const exists = currentIds.indexOf(item.id) !== -1;

    const nextIds = exists
        ? currentIds.filter(id => id !== item.id)
        : [...currentIds, item.id];

    AdminManagePage.state.adminDetail = {
        ...AdminManagePage.state.adminDetail,
        detailAuthCodeIds: nextIds
    };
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

//사원 상세 api
AdminManagePage.getAdminDetail = function(){
    ApiClient.request({
        url: '/api/system/users/get-admin-detail',
        method: 'GET',
        data: {
            id: AdminManagePage.state.selectedAdminId
        }
    }).done(function(res) {
        AdminManagePage.state.adminDetail = res.data;
    });
}

//부서,직급,권한 그룹,세부 권한 리스트 가져오기
AdminManagePage.getDetailCodeList = function (){
    const codes = [
        CommonUtil.DEPARTMENT_GROUP_CODE,
        CommonUtil.JOB_GRADE_GROUP_CODE,
        CommonUtil.AUTH_GROUP_GROUP_CODE,
        CommonUtil.DETAIL_AUTH_GROUP_CODE
    ].join(',');

    ApiClient.request({
        url: '/api/common/using-detail-code-list',
        method: 'GET',
        data: {
            groupCodeIds: codes
        }
    }).done(function(res) {
        AdminManagePage.state.commonCodeList = res.data;

        const currentIds = AdminManagePage.state.adminDetail.detailAuthCodeIds || [];
        CommonUtil.syncBindElements('adminDetail.detailAuthCodeIds', currentIds);
    });
}

//신규 사원 등록하기
AdminManagePage.addAdmin = function (){
    ApiClient.request({
        url: '/api/system/users/create-admin-user',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(AdminAddModal.state),
    }).done(function(res) {
        AdminManagePage.searchAdminList();
        AdminManagePage.closeAddAdminModal();
    });
}

//사원 상세 정보 수정하기
AdminManagePage.modifyAdmin = function (){
    ApiClient.request({
        url: '/api/system/users/update-admin-user',
        method: 'PATCH',
        contentType: 'application/json',
        data: JSON.stringify({
            ...AdminManagePage.state.adminDetail,
            id: AdminManagePage.state.selectedAdminId
        }),
    }).done(function(res) {
        AdminManagePage.searchAdminList();
    });
}

//사번 중복확인
AdminManagePage.userNumberDuplicateCheck = function (){
    ApiClient.request({
        url: '/api/system/users/user-number-check',
        method: 'GET',
        data: {
            userNumber: AdminAddModal.state.userNumber
        }
    }).done(function(res) {
        const isDuplicate = res.data.isDuplicate;
        AdminAddModal.state.isDuplicateCheck = !isDuplicate;

        if(isDuplicate) {
            alert("중복된 사번입니다.")
        }else{
            alert("사용할 수 있는 사번입니다.")
        }
    });
}

$(document).ready(function() {
    AdminManagePage.searchAdminList();
    AdminManagePage.getDetailCodeList();
});