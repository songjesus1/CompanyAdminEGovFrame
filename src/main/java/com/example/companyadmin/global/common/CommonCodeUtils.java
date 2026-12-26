package com.example.companyadmin.global.common;

import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;

import java.util.List;

public class CommonCodeUtils {
    public static final String DEPARTMENT_GROUP_CODE = "DEPT_CD";//부서코드
    public static final String JOB_GRADE_GROUP_CODE = "POS_CD";//직급코드
    public static final String AUTH_GROUP_GROUP_CODE = "AUTH_GRP";//권한 그룹 코드
    public static final String DETAIL_AUTH_GROUP_CODE = "DTL_AUTH_CD";//세부 권한 코드

    public static final String ASSET_TYPE_GROUP_CODE = "AST_TYPE";//자산 분류 코드
    public static final String ASSET_STATUS_GROUP_CODE = "AST_STATUS";//자산 상태 코드
    public static final String WARRANTY_PERIOD_GROUP_CODE = "WRNT_PRD";//보증 기간 코드

    public static final String PROPOSAL_DOCUMENT_TYPE = "DOC_TYPE";//기안문 문서 종류 코드

    public static final String ASSET_RETURN_CODE = "RET"; // 자산 반납 코드
    public static final String ASSET_REPAIR_CODE = "REP"; // 자산 수리 코드

    public static final String ASSET_ACQUISITION_REQUEST_DETAIL_TYPE = "ACQ"; //기안문 문서-자산 취득 신청
    public static final String ASSET_STATUS_REMAIN = "REMAIN"; //자산-재고
    public static final String ASSET_STATUS_USING = "USING"; //자산-사용중

    public static final String APPROVAL_STATUS = "APPROVAL_STATUS";//기안문 승인 상태
    public static final String APPROVAL_COMPLETE = "APPROVAL_COMPLETE";//승인 완료
    public static final String APPROVAL_REJECT = "REJECT";//반려

    public static final String DRAFT_APPROVAL_TYPE = "DRAFT_APPROVAL_TYPE"; // 내 기안 / 결재 구분

    public static List<String> adminUserGroupCodes = List.of(
            DEPARTMENT_GROUP_CODE,
            JOB_GRADE_GROUP_CODE,
            AUTH_GROUP_GROUP_CODE
    );

    //상세코드가 그룹코드에 소속되어 있는지 검증 함수
    public static CommonDetailCode validateCode(CommonDetailCode detailCode, CommonGroupCode groupCode, ErrorCode errorCode) {
        if (detailCode == null || groupCode == null || !detailCode.getCommonGroupCodeId().equals(groupCode.getId())) {
            throw new CustomException(errorCode);
        }
        return detailCode;
    }
}
