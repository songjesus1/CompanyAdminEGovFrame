// 전역 네임스페이스 선언 (다른 JS 변수와 충돌 방지)
window.CommonUtil = window.CommonUtil || {};

// LayoutSize 상수 정의 (Enum 대체)
const LayoutSize = {
    FIX_SIZE: 'fixSize',
    FILL_MAX_SIZE: 'fillMaxSize',
    WRAP_CONTENT: 'wrapContent'
};

// 너비 계산 공통 함수
CommonUtil.getComponentWidth = function(sizeType, fixWidth) {
    if (sizeType === LayoutSize.FIX_SIZE) {
        return typeof fixWidth === 'number' ? fixWidth + 'px' : fixWidth;
    }
    if (sizeType === LayoutSize.FILL_MAX_SIZE) {
        return '100%';
    }
    return undefined;
};

// 상태 변경 시 HTML 속성을 자동 업데이트하는 함수
CommonUtil.createState = function(initialState, onChangeCallback) {
    // Proxy 객체를 변수에 먼저 할당
    const proxy = new Proxy(initialState, {
        set: function(target, key, value) {
            target[key] = value;

            // 해당 상태 키와 연결된 모든 UI 자동 업데이트
            CommonUtil.syncBindElements(key, value);

            // 원본 target 대신 proxy 자체를 넘겨주어 내부에서 다른 state 변경 시에도 감지되게 함
            if (typeof onChangeCallback === 'function') {
                onChangeCallback(proxy, key, value);
            }
            return true;
        }
    });

    // 초기 렌더링 시점에도 HTML 상태 동기화
    setTimeout(function() {
        Object.keys(initialState).forEach(function(key) {
            CommonUtil.syncBindElements(key, initialState[key]);
        });
    }, 0);

    return proxy;
};

// data-bind-disabled 속성이 붙은 컴포넌트를 찾아 자동 제어
CommonUtil.syncBindElements = function(key, value) {
    // !value (false일 때 disabled 적용)
    $('[data-bind-disabled="' + key + '"]').each(function() {
        let $el = $(this);
        let isDisabled = !value; // isValid가 false면 disabled = true

        if (isDisabled) {
            $el.addClass('is-disabled').attr('aria-disabled', 'true');
        } else {
            $el.removeClass('is-disabled').removeAttr('aria-disabled');
        }
    });
};

// 배경(Overlay) 클릭 및 ESC 키로 닫기 공통 이벤트
$(document).ready(function() {
    $(document).on('click', '.cmm-dialog-overlay', function() {
        $(this).fadeOut(150);
    });

    $(document).on('keydown', function(e) {
        if (e.key === 'Escape') {
            $('.cmm-dialog-overlay:visible').fadeOut(150);
        }
    });
});

CommonUtil.syncBindElements = function(key, value) {
    $('[data-bind-disabled="' + key + '"]').each(function() {
        let $el = $(this);
        let isDisabled = !value;

        if (isDisabled) {
            $el.addClass('is-disabled').attr('aria-disabled', 'true');
        } else {
            $el.removeClass('is-disabled').removeAttr('aria-disabled');
        }
    });

    $('[data-bind-open="' + key + '"]').each(function() {
        let $dialog = $(this);
        if (value) {
            $dialog.fadeIn(150).css('display', 'flex');
        } else {
            $dialog.fadeOut(150);
        }
    });

    $('[data-bind-text="' + key + '"]').each(function() {
        $(this).text(value || '');
    });
};
