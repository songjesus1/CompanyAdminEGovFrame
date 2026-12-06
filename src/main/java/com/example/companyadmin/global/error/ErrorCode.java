package com.example.companyadmin.global.error;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "COMMON_001", "입력값을 올바른 조건으로 입력해주세요."),

    INVALID_LOGIN_CREDENTIALS(HttpStatus.UNAUTHORIZED, "AUTH_001", "아이디 또는 비밀번호가 틀렸습니다."),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "AUTH_002", "유효하지 않거나 만료된 토큰입니다."),

    NO_GROUP_CODE_SEARCHED(HttpStatus.NOT_FOUND, "SYSTEM_CODE_001", "해당 id의 그룹코드를 찾을 수 없습니다."),
    NO_DETAIL_CODE_SEARCHED(HttpStatus.NOT_FOUND, "SYSTEM_CODE_002", "해당 id의 상세코드를 찾을 수 없습니다."),

    NO_DEPARTMENT_CODE_SEARCHED(HttpStatus.NOT_FOUND, "SYSTEM_ADMIN_001", "해당 id의 부서코드를 찾을 수 없습니다."),
    NO_JOB_GRADE_CODE_SEARCHED(HttpStatus.NOT_FOUND, "SYSTEM_ADMIN_002", "해당 id의 직급코드를 찾을 수 없습니다."),
    NO_AUTH_GROUP_CODE_SEARCHED(HttpStatus.NOT_FOUND, "SYSTEM_ADMIN_003", "해당 id의 권한 그룹 코드를 찾을 수 없습니다."),
    NO_DETAIL_AUTH_CODE_SEARCHED(HttpStatus.NOT_FOUND, "SYSTEM_ADMIN_004", "해당 id의 세부 권한 코드를 찾을 수 없습니다."),
    NO_ADMIN_FOUND(HttpStatus.NOT_FOUND, "SYSTEM_ADMIN_005", "해당 id의 사원을 찾을 수 없습니다."),

    NO_ASSET_TYPE_CODE_SEARCHED(HttpStatus.NOT_FOUND, "ASSET_MANAGER_001", "해당 id의 자산 분류 코드를 찾을 수 없습니다."),
    NO_ASSET_STATUS_CODE_SEARCHED(HttpStatus.NOT_FOUND, "ASSET_MANAGER_002", "해당 id의 자산 상태 코드를 찾을 수 없습니다."),
    NO_ASSET_WARRANTY_PERIOD_CODE_SEARCHED(HttpStatus.NOT_FOUND, "ASSET_MANAGER_003", "해당 id의 보증 기간 코드를 찾을 수 없습니다."),
    NO_ASSET_FOUND(HttpStatus.NOT_FOUND, "ASSET_MANAGER_004", "해당 id의 자산을 찾을 수 없습니다."),

    NO_PROPOSAL_DOC_TYPE_CODE_SEARCHED(HttpStatus.NOT_FOUND, "PROPOSAL_WRITE_001", "해당 id의 기안문 문서 종류를 찾을 수 없습니다."),
    ASSET_STATUS_TYPE_NOT_MATCH(HttpStatus.BAD_REQUEST, "PROPOSAL_WRITE_002", "신청하려는 문서 종류와 자산 상태가 맞지 않습니다."),

    PROPOSAL_MANAGER_ADMIN_NOT_MATCH(HttpStatus.FORBIDDEN, "PROPOSAL_PENDING_001", "자산 담당자가 일치하지 않습니다."),

    NO_DRAFT_APPROVAL_TYPE_CODE_SEARCHED(HttpStatus.NOT_FOUND, "APPROVAL_HISTORY_001", "해당 id의 내 기안 / 결재 구분 을 찾을 수 없습니다."),
    NO_APPROVAL_STATUS_TYPE_CODE_SEARCHED(HttpStatus.NOT_FOUND, "APPROVAL_HISTORY_002", "해당 id의 문서 상태를 찾을 수 없습니다."),
    ;

    private final HttpStatus status;
    private final String code;
    private final String message;
}
