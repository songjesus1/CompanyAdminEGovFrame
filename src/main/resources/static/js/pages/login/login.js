window.LoginPage = window.LoginPage || {};

// CommonUtil.createState로 반응형 상태 생성
LoginPage.state = CommonUtil.createState({
    userNumber: '',
    password: '',
    isValid: false,
    isErrorOpen: false,
    errorMessage: ''
}, function(state, changedKey) {
    // userNumber나 password가 바뀔 때마다 isValid 값만 계산해서 대입
    if (changedKey === 'userNumber' || changedKey === 'password') {
        state.isValid = state.userNumber.trim() !== '' && state.password.trim() !== '';
    }
});

// onInput에서 호출할 값 변경 핸들러
LoginPage.handleInput = function(field, value) {
    LoginPage.state[field] = value;
};

LoginPage.closeErrorDialog = function() {
    LoginPage.state.isErrorOpen = false;
};

LoginPage.submitLogin = function() {
    if (!LoginPage.state.isValid) return;

    $.ajax({
        url: '/api/auth/login',
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            userNumber: LoginPage.state.userNumber,
            password: LoginPage.state.password
        }),
        success: function (res) {
            localStorage.setItem('accessToken', res.data.accessToken);
            localStorage.setItem('refreshToken', res.data.refreshToken);
            location.href = '/dashboard';
        },
        error: function (jqXHR, textStatus, errorThrown) {
            if (jqXHR.responseJSON && jqXHR.responseJSON.message) {
                LoginPage.state.errorMessage = jqXHR.responseJSON.message;
                LoginPage.state.isErrorOpen = true;
            }
        },
    });
};

LoginPage.togglePassword = function(iconEl) {
    let $icon = $(iconEl);
    let $input = $icon.siblings('.text-field-input');
    let isPassword = $input.attr('type') === 'password';

    if (isPassword) {
        $input.attr('type', 'text');
        $icon.attr('src', '/images/eye_off.png');
    } else {
        $input.attr('type', 'password');
        $icon.attr('src', '/images/eye.png');
    }
};
