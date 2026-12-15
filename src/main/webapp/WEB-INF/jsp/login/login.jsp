<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="cmm" tagdir="/WEB-INF/tags/common" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<cmm:loginlayout>
    <div style="display: flex; flex-direction: column; gap: 10px; width: 100%; align-items: center;">
        <div style="display: flex; gap: 10px">
            <img src="/images/logo.png" alt="스마트자산" style="width: 24px; height: 24px;" />
            <text:text text="스마트자산" weight="BOLD" color="--color-title" />
        </div>
        <text:text text="전자결재 및 자산·비품 통합 관리 시스템" weight="BOLD" color="--color-title" />
        <input:textfield
            title="사번"
            componentSize="MEDIUM"
            type="text"
            value=""
            placeholder="사번을 입력하세요"
            leftIcon="/images/user.png"
            sizeType="FIX_SIZE"
            fixWidth="300"
            disabled="false"
            onInput="LoginPage.handleInput('userNumber', this.value)" />

        <input:textfield
            title="비밀번호"
            componentSize="MEDIUM"
            type="password"
            value=""
            placeholder="비밀번호를 입력하세요"
            leftIcon="/images/lock.png"
            rightIcon="/images/eye.png"
            onRightIconClick="LoginPage.togglePassword(this)"
            sizeType="FIX_SIZE"
            fixWidth="300"
            disabled="false"
            onInput="LoginPage.handleInput('password', this.value)" />

        <button:primarybutton
            text="로그인"
            sizeType="FIX_SIZE"
            fixWidth="300"
            onClick="LoginPage.submitLogin()"
            bindDisabled="isValid"/>
    </div>

    <dialog:customDialog
        title="로그인 실패"
        bindOpen="isErrorOpen"
        onClose="LoginPage.closeErrorDialog()">
        <div style="display: flex; flex-direction: column; gap: 10px; padding: 10px;">
            <%-- 오류 메시지가 자동으로 바인딩되는 영역 --%>
            <p data-bind-text="errorMessage" style="width: 100%; text-align: center; font-size: 14px; color: var(--color-black);"></p>

            <div class="horizontalButtonList">
                <button:primarybutton
                    text="확인"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    onClick="LoginPage.closeErrorDialog()" />
            </div>
        </div>
    </dialog:customDialog>

    <script src="/js/pages/login/login.js"></script>
</cmm:loginlayout>