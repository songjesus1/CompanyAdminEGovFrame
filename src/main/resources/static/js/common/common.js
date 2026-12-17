// 전역 네임스페이스 선언 (다른 JS 변수와 충돌 방지)
window.CommonUtil = window.CommonUtil || {};

// LayoutSize 상수 정의 (Enum 대체)
const LayoutSize = {
    FIX_SIZE: 'fixSize',
    FILL_MAX_SIZE: 'fillMaxSize',
    WRAP_CONTENT: 'wrapContent'
};

CommonUtil.isDigitsOnly = (str) => typeof str === 'string' && /^[0-9]+$/.test(str);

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
    if (Array.isArray(value)) {
        $('[data-bind-list="' + key + '"]').each(function() {
            let $container = $(this);
            let templateHtml = $container.find('template').html();
            if (!templateHtml) return;

            // 기존 렌더링된 행 제거 (<template> 태그는 보존)
            $container.children().not('template').remove();

            // 데이터가 없을 때 빈 안내 문구 처리 (선택사항)
            let emptyText = $container.attr('data-empty-text');
            if (value.length === 0 && emptyText) {
                let colCount = $(templateHtml).find('td, th').length || 1;
                $container.append('<tr><td colspan="' + colCount + '" class="cmm-table__empty">' + emptyText + '</td></tr>');
                return;
            }

            // 배열 순회하며 행 복제 및 데이터 매핑
            value.forEach(function(item, index) {
                let $row = $(templateHtml);

                // 행 전체에 원본 데이터 보관 (행 클릭 이벤트에서 활용 가능)
                $row.data('item', item);

                // data-field="필드명" 속성을 가진 요소에 값 주입
                $row.find('[data-field]').each(function() {
                    let $cell = $(this);
                    let fieldName = $cell.attr('data-field');
                    let cellValue = (fieldName === '$index') ? (index + 1) : item[fieldName];

                    $cell.text(cellValue !== null && cellValue !== undefined ? cellValue : '');
                    // 상태 배지 스타일링을 위해 data-status 속성도 함께 부여
                    $cell.attr('data-value', cellValue);
                });

                $row.find('[data-bind-radio]').each(function() {
                    let $radio = $(this);
                    let valueField = $radio.attr('data-value-field'); // 어떤 필드를 값으로 쓸지 지정
                    if (valueField && item[valueField] !== undefined) {
                        $radio.attr('data-radio-value', item[valueField]);
                    }
                });

                $container.append($row);
            });
        });
        return;
    }

    // 페이지네이션 바인딩 (pageButton.tag 템플릿 + 아이콘 이미지 방식)
    let $paginations = $('[data-bind-pagination="' + key + '"]');
    if ($paginations.length > 0 && value && typeof value === 'object') {
        $paginations.each(function() {
            let $container = $(this);
            let onPageChange = $container.attr('data-on-page-change');
            let blockSize = parseInt($container.attr('data-block-size') || '5', 10);

            let currentPage = parseInt(value.page || 1, 10);
            let totalPages = parseInt(value.totalPages || 0, 10);

            let $listWrap = $container.find('.cmm-page-list');
            let templateHtml = $listWrap.find('template').html();
            let $prevIcon = $container.find('.cmm-page-prev');
            let $nextIcon = $container.find('.cmm-page-next');

            // 기존 페이지 버튼 초기화 (<template> 보존)
            $listWrap.children().not('template').remove();

            if (totalPages <= 0) {
                $container.hide();
                return;
            }
            $container.css('display', 'inline-flex');

            // 5페이지 단위 시작/끝 번호 계산 (6페이지면 6~10)
            let currentBlock = Math.ceil(currentPage / blockSize);
            let startPage = (currentBlock - 1) * blockSize + 1;
            let endPage = Math.min(startPage + blockSize - 1, totalPages);

            // 왼쪽 이전 화살표 아이콘 제어 (이전 블록의 마지막 페이지로 이동)
            let prevTarget = Math.max(1, startPage - 1);
            if (currentPage <= 1) {
                $prevIcon.addClass('is-disabled').removeAttr('onclick');
            } else {
                $prevIcon.removeClass('is-disabled');
                if (onPageChange) $prevIcon.attr('onclick', onPageChange + '(' + prevTarget + ')');
            }

            // pageButton.tag 템플릿을 복제하여 startPage ~ endPage 렌더링
            for (let p = startPage; p <= endPage; p++) {
                let $btn = $(templateHtml);
                let $textEl = $btn.children('div');
                let isCurrent = (p === currentPage);

                $textEl.text(p);

                if (isCurrent) {
                    $btn.removeClass('is-off').removeAttr('onclick');
                    $textEl.css('color', 'var(--color-white)');
                } else {
                    $btn.addClass('is-off');
                    $textEl.css('color', 'var(--color-black)');
                    if (onPageChange) {
                        $btn.attr('onclick', onPageChange + '(' + p + ')');
                    }
                }

                $listWrap.append($btn);
            }

            // 오른쪽 다음 화살표 아이콘 제어 (다음 블록의 첫 페이지, 예: 6으로 이동)
            let nextTarget = Math.min(totalPages, endPage + 1);
            if (currentPage >= totalPages) {
                $nextIcon.addClass('is-disabled').removeAttr('onclick');
            } else {
                $nextIcon.removeClass('is-disabled');
                if (onPageChange) $nextIcon.attr('onclick', onPageChange + '(' + nextTarget + ')');
            }
        });
        return;
    }

    if (value !== null && typeof value === 'object' && !Array.isArray(value)) {
        Object.keys(value).forEach(function(subKey) {
            CommonUtil.syncBindElements(key + '.' + subKey, value[subKey]);
        });
        return;
    }

    $('[data-bind-checked="' + key + '"]').each(function() {
        let $el = $(this);
        let $icon = $el.find('.checkIcon');
        let checked = Boolean(value);

        // HTML에 심어둔 각 컴포넌트별 on/off 이미지 경로 읽기
        let onSrc = $el.attr('data-on-src');
        let offSrc = $el.attr('data-off-src');

        if (checked) {
            $el.addClass('is-checked');
            if (onSrc) $icon.attr('src', onSrc);
        } else {
            $el.removeClass('is-checked');
            if (offSrc) $icon.attr('src', offSrc);
        }
    });

    $('[data-bind-radio="' + key + '"]').each(function() {
        let $el = $(this);
        let $icon = $el.find('.checkIcon');
        let myValue = String($el.attr('data-radio-value') || '');
        let isMatch = (value !== null && value !== undefined && myValue === String(value));

        let onSrc = $el.attr('data-on-src');
        let offSrc = $el.attr('data-off-src');

        if (isMatch) {
            $el.addClass('is-checked');
            if (onSrc) $icon.attr('src', onSrc);
        } else {
            $el.removeClass('is-checked');
            if (offSrc) $icon.attr('src', offSrc);
        }
    });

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

    $('[data-bind-value="' + key + '"]').each(function() {
        let newVal = (value !== null && value !== undefined) ? value : '';
        // 사용자가 타이핑 중일 때 커서가 튀는 것을 방지하기 위해 값이 다를 때만 반영
        if ($(this).val() !== String(newVal)) {
            $(this).val(newVal);
        }
    });
};
