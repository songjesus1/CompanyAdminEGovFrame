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
        // 리스트 테이블 바인딩 (data-bind-list)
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

                // 행 내부 라디오버튼에 비교 값 주입
                $row.find('[data-bind-radio]').each(function() {
                    let $radio = $(this);
                    let valueField = $radio.attr('data-value-field');
                    if (valueField && item[valueField] !== undefined) {
                        $radio.attr('data-radio-value', item[valueField]);
                    }
                });

                // 행 내부 다중 선택 체크박스에 비교 값 주입
                $row.find('[data-bind-checkbox-list]').addBack('[data-bind-checkbox-list]').each(function() {
                    let $chk = $(this);
                    let valueField = $chk.attr('data-value-field');
                    let textField = $chk.attr('data-text-field');

                    // 비교할 ID 값 주입 (예: item.id)
                    if (valueField && item[valueField] !== undefined) {
                        $chk.attr('data-checkbox-value', item[valueField]);
                    }

                    // 우측 라벨 텍스트 주입 (예: item.detailCodeName -> '기안문 작성')
                    if (textField && item[textField] !== undefined) {
                        $chk.children('div').text(item[textField]);
                    }

                    // 원본 item 객체 보관
                    $chk.data('item', item);
                });

                $container.append($row);
            });
        });

        // 다중 선택 체크박스 배열 상태 바인딩 (data-bind-checkbox-list)
        $('[data-bind-checkbox-list="' + key + '"]').each(function() {
            let $el = $(this);
            let $icon = $el.find('.checkIcon');
            let myValue = String($el.attr('data-checkbox-value') || '');

            // 배열(value)에 현재 체크박스의 값(myValue)이 포함되어 있는지 확인
            let isMatch = value.map(String).indexOf(myValue) !== -1;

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

        $('[data-bind-selector-options="' + key + '"]').each(function() {
            let $list = $(this);
            let $selector = $list.closest('.cmm-selector');
            let templateHtml = $list.find('template').html();
            if (!templateHtml) return;

            let labelField = $selector.attr('data-label-field') || 'label';
            let valueField = $selector.attr('data-value-field') || 'value';

            $list.children().not('template').remove();

            value.forEach(function(opt) {
                let $li = $(templateHtml);
                $li.text(opt[labelField]);
                $li.attr('data-opt-value', opt[valueField]);
                $li.data('option', opt);
                $list.append($li);
            });

            // 옵션이 늦게 로드되었을 경우 현재 선택된 값과 라벨 재동기화
            let currentVal = $selector.attr('data-current-value');
            if (currentVal !== undefined) {
                CommonUtil.updateSelectorDisplay($selector, currentVal);
            }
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

    // 중첩 객체 재귀 처리
    if (value !== null && typeof value === 'object' && !Array.isArray(value)) {
        Object.keys(value).forEach(function(subKey) {
            CommonUtil.syncBindElements(key + '.' + subKey, value[subKey]);
        });
        return;
    }

    // 단일 체크박스 Boolean 바인딩 (data-bind-checked)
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

    // 라디오버튼 단일 선택 값 바인딩 (data-bind-radio)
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

    // 활성화/비활성화 바인딩 (data-bind-disabled)
    $('[data-bind-disabled="' + key + '"]').each(function() {
        let $el = $(this);
        let isDisabled = !value;

        if (isDisabled) {
            $el.addClass('is-disabled').attr('aria-disabled', 'true');
        } else {
            $el.removeClass('is-disabled').removeAttr('aria-disabled');
        }
    });

    // 모달/다이얼로그 열림·닫힘 바인딩 (data-bind-open)
    $('[data-bind-open="' + key + '"]').each(function() {
        let $dialog = $(this);
        if (value) {
            $dialog.fadeIn(150).css('display', 'flex');
        } else {
            $dialog.fadeOut(150);
        }
    });

    // 텍스트 출력 바인딩 (data-bind-text)
    $('[data-bind-text="' + key + '"]').each(function() {
        $(this).text(value !== null && value !== undefined ? value : '');
    });

    // 입력 필드(input, textarea, select) 값 바인딩 (data-bind-value)
    $('[data-bind-value="' + key + '"]').each(function() {
        let newVal = (value !== null && value !== undefined) ? value : '';
        if ($(this).val() !== String(newVal)) {
            $(this).val(newVal);
        }
    });

    $('[data-bind-selector="' + key + '"]').each(function() {
        let $selector = $(this);
        $selector.attr('data-current-value', value !== null && value !== undefined ? value : '');
        CommonUtil.updateSelectorDisplay($selector, value);
    });
};

CommonUtil.toggleSelector = function(boxEl, event) {
    event.stopPropagation();
    let $selector = $(boxEl).closest('.cmm-selector');
    let isAlreadyOpen = $selector.hasClass('is-open');

    // 다른 열려 있는 셀렉터들은 모두 닫기
    $('.cmm-selector.is-open').removeClass('is-open');

    // 닫혀 있었다면 열기 (이미 열려 있었다면 위에서 닫혔으므로 토글 완료)
    if (!isAlreadyOpen) {
        $selector.addClass('is-open');
    }
};

// 드롭다운 아이템 클릭 시 선택 및 닫기
CommonUtil.selectSelectorItem = function(itemEl, event) {
    event.stopPropagation();
    let $item = $(itemEl);
    let $selector = $item.closest('.cmm-selector');
    let selectedData = $item.data('option');
    let onSelect = $selector.attr('data-on-select');

    // 드롭다운 닫기
    $selector.removeClass('is-open');

    // onSelect 핸들러가 지정되어 있으면 선택된 옵션 객체 전달
    if (onSelect) {
        // 문자열 함수 경로(예: 'UserPage.onSelectRole') 실행
        let fn = onSelect.split('.').reduce(function(obj, key) { return obj && obj[key]; }, window);
        if (typeof fn === 'function') {
            fn(selectedData);
        }
    }
};

CommonUtil.updateSelectorDisplay = function($selector, value) {
    let $textEl = $selector.find('.cmm-selector__text');
    let placeholder = $textEl.attr('data-placeholder');
    let $items = $selector.find('.cmm-selector__item');

    $items.removeClass('is-selected');

    if (value === null || value === undefined || value === '') {
        $textEl.text(placeholder).addClass('is-placeholder');
        return;
    }

    let matchedText = null;
    $items.each(function() {
        if (String($(this).attr('data-opt-value')) === String(value)) {
            $(this).addClass('is-selected');
            matchedText = $(this).text();
        }
    });

    if (matchedText !== null) {
        $textEl.text(matchedText).removeClass('is-placeholder');
    } else {
        $textEl.text(placeholder).addClass('is-placeholder');
    }
};

// 화면 바깥 영역 클릭 시 열려 있는 셀렉터 모두 닫기
$(document).ready(function() {
    $(document).on('click', function() {
        $('.cmm-selector.is-open').removeClass('is-open');
    });
});

