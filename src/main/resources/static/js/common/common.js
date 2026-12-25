// 전역 네임스페이스 선언 (다른 JS 변수와 충돌 방지)
window.CommonUtil = window.CommonUtil || {};

CommonUtil.allDetailCode = {
    id: 0,
    detailCodeId: "",
    detailCodeName: "전체"
}

// LayoutSize 상수 정의 (Enum 대체)
const LayoutSize = {
    FIX_SIZE: 'fixSize',
    FILL_MAX_SIZE: 'fillMaxSize',
    WRAP_CONTENT: 'wrapContent'
};

CommonUtil.formatFileSize = function(bytes) {
    if (bytes === null || bytes === undefined || bytes === '' || isNaN(bytes)) return '';
    const num = Number(bytes);
    if (num === 0) return '0 B';

    const units = ['B', 'KB', 'MB', 'GB', 'TB'];
    const i = Math.floor(Math.log(num) / Math.log(1024));
    const size = (num / Math.pow(1024, i)).toFixed(i === 0 ? 0 : 1);

    // 1.0 MB -> 1 MB 처럼 깔끔하게 보이게 하려면 .replace(/\.0$/, '') 추가
    return size.replace(/\.0$/, '') + ' ' + units[i];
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
    $('[data-bind-visible="' + key + '"]').each(function() {
        // 리스트 템플릿 안의 요소는 행 렌더링 시 처리
        if ($(this).closest('[data-bind-list]').length > 0) return;

        $(this).toggle(Boolean(value));
    });

    let $fileBindings = $('[data-bind-file="' + key + '"]');
    if ($fileBindings.length > 0) {
        $fileBindings.each(function() {
            let $el = $(this);

            // value가 null이거나 객체가 아니면 숨김 처리 (삭제 버튼 클릭 시)
            if (!value || typeof value !== 'object') {
                $el.hide();
                return;
            }

            let nameField = $el.attr('data-name-field') || 'name';
            let sizeField = $el.attr('data-size-field') || 'size';
            let urlField = $el.attr('data-url-field') || 'fileDownloadUrl';

            let fileName = value[nameField];
            let rawSize = value[sizeField];
            let fileUrl = value[urlField];

            if (!fileName) {
                $el.hide();
                return;
            }

            $el.show();
            $el.data('file', value);
            $el.attr('data-file-url', fileUrl || '');

            // 다운로드용(.cmm-file-download__*)과 업로드용(.cmm-file-item__*) 클래스 모두 반영
            $el.find('.cmm-file-download__name, .cmm-file-item__name').text(fileName);

            let formattedSize = CommonUtil.formatFileSize(rawSize);
            $el.find('.cmm-file-download__size, .cmm-file-item__size').text(formattedSize ? '[' + formattedSize + ']' : '');
        });
    }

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
                $row.find('[data-field], [data-bind-text]').each(function() {
                    let $cell = $(this);
                    let fieldName = $cell.attr('data-field') || $cell.attr('data-bind-text');
                    let defaultText = $cell.attr('data-default') ?? '';
                    let format = $cell.attr('data-format'); // 포맷 속성 확인
                    let cellValue = (fieldName === '$index') ? (index + 1) : item[fieldName];

                    let isEmpty = (cellValue === null || cellValue === undefined || cellValue === '');
                    let displayText = isEmpty ? defaultText : cellValue;

                    // data-format="bracket"일 경우 값이 있을 때만 [1.2 MB] 형태로 감싸기
                    if (!isEmpty && format === 'bracket') {
                        displayText = '[' + displayText + ']';
                    }

                    $cell.text(displayText);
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

                $row.find('[data-bind-visible]').each(function() {
                    const key = $(this).data('bind-visible');
                    const isVisible = Boolean(item[key]);

                    // 레이아웃(셀 높이/너비)을 유지하려면 visibility 사용, 아예 공간을 없애려면 .toggle(isVisible) 사용
                    $(this).css('visibility', isVisible ? 'visible' : 'hidden');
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

// 오늘 날짜 'YYYY-MM-DD' 반환 헬퍼
CommonUtil.getTodayStr = function() {
    let d = new Date();
    let yyyy = d.getFullYear();
    let mm = String(d.getMonth() + 1).padStart(2, '0');
    let dd = String(d.getDate()).padStart(2, '0');
    return yyyy + '-' + mm + '-' + dd;
};

// 본체 클릭 시 열기 / 저장 없이 닫기 토글
CommonUtil.toggleDatePicker = function(boxEl, event) {
    event.stopPropagation();
    let $picker = $(boxEl).closest('.cmm-datepicker');
    let isAlreadyOpen = $picker.hasClass('is-open');

    // 다른 열린 팝오버 모두 닫기
    $('.cmm-datepicker.is-open').removeClass('is-open');

    // 닫혀 있었다면 열면서 현재 확정 값 기준으로 임시 상태 초기화 후 달력 렌더링
    if (!isAlreadyOpen) {
        let isRange = $picker.attr('data-is-range') === 'true';
        let startVal = $picker.attr('data-val-start') || CommonUtil.getTodayStr();
        let endVal = $picker.attr('data-val-end') || startVal;

        $picker.data('tempStart', startVal);
        $picker.data('tempEnd', endVal);

        CommonUtil.renderCalendar($picker.find('.cmm-calendar[data-role="start"]'), startVal, 'start');
        if (isRange) {
            CommonUtil.renderCalendar($picker.find('.cmm-calendar[data-role="end"]'), endVal, 'end');
        }

        $picker.addClass('is-open');
    }
};

// 달력 그리드 렌더링
CommonUtil.renderCalendar = function($calEl, selectedDateStr, role, viewYear, viewMonth) {
    let parts = selectedDateStr.split('-').map(Number);
    let year = viewYear !== undefined ? viewYear : parts[0];
    let month = viewMonth !== undefined ? viewMonth : parts[1]; // 1~12

    let firstDay = new Date(year, month - 1, 1).getDay();
    let lastDate = new Date(year, month, 0).getDate();

    let html = '<div class="cmm-calendar__header">' +
        '<button type="button" class="cmm-calendar__nav" data-dir="-1">&#10094;</button>' +
        '<span>' + year + '.' + String(month).padStart(2, '0') + '</span>' +
        '<button type="button" class="cmm-calendar__nav" data-dir="1">&#10095;</button>' +
        '</div><div class="cmm-calendar__grid">';

    ['일', '월', '화', '수', '목', '금', '토'].forEach(function(w) {
        html += '<div class="cmm-calendar__weekday">' + w + '</div>';
    });

    for (let i = 0; i < firstDay; i++) {
        html += '<div class="cmm-calendar__day is-empty"></div>';
    }

    for (let d = 1; d <= lastDate; d++) {
        let dateStr = year + '-' + String(month).padStart(2, '0') + '-' + String(d).padStart(2, '0');
        let isSel = (dateStr === selectedDateStr) ? ' is-selected' : '';
        html += '<div class="cmm-calendar__day' + isSel + '" data-date="' + dateStr + '">' + d + '</div>';
    }
    html += '</div>';
    $calEl.html(html);

    // 월 이동 버튼 이벤트
    $calEl.find('.cmm-calendar__nav').on('click', function(e) {
        e.stopPropagation();
        let dir = parseInt($(this).attr('data-dir'), 10);
        let nextDate = new Date(year, month - 1 + dir, 1);
        let $picker = $calEl.closest('.cmm-datepicker');
        let currentSel = role === 'start' ? $picker.data('tempStart') : $picker.data('tempEnd');
        CommonUtil.renderCalendar($calEl, currentSel, role, nextDate.getFullYear(), nextDate.getMonth() + 1);
    });

    // 날짜 셀 클릭 이벤트 (임시 상태만 변경, 아직 저장 안 됨)
    $calEl.find('.cmm-calendar__day:not(.is-empty)').on('click', function(e) {
        e.stopPropagation();
        let picked = $(this).attr('data-date');
        let $picker = $calEl.closest('.cmm-datepicker');

        if (role === 'start') {
            $picker.data('tempStart', picked);
        } else {
            $picker.data('tempEnd', picked);
        }
        CommonUtil.renderCalendar($calEl, picked, role, year, month);
    });
};

// '저장' 버튼 클릭 시 확정 상태 업데이트 및 닫기
CommonUtil.saveDatePicker = function(btnEl) {
    let $picker = $(btnEl).closest('.cmm-datepicker');
    let isRange = $picker.attr('data-is-range') === 'true';
    let startKey = $picker.attr('data-bind-start');
    let endKey = $picker.attr('data-bind-end');
    let onSave = $picker.attr('data-on-save');

    let finalStart = $picker.data('tempStart');
    let finalEnd = $picker.data('tempEnd');

    // 시작일이 종료일보다 늦으면 자동 보정
    if (isRange && finalStart > finalEnd) {
        let tmp = finalStart;
        finalStart = finalEnd;
        finalEnd = tmp;
    }

    // 페이지 state 객체 찾아 값 반영 (Proxy 트리거)
    let stateOwner = $picker.data('stateOwner');
    if (stateOwner) {
        CommonUtil.setNestedState(stateOwner, startKey, finalStart);
        if (isRange && endKey) {
            CommonUtil.setNestedState(stateOwner, endKey, finalEnd);
        }
    }

    // 화면 표시 업데이트 및 닫기
    $picker.attr('data-val-start', finalStart);
    if (isRange) $picker.attr('data-val-end', finalEnd);
    CommonUtil.updateDatePickerDisplay($picker);
    $picker.removeClass('is-open');

    if (onSave) {
        let fn = onSave.split('.').reduce(function(obj, k) { return obj && obj[k]; }, window);
        if (typeof fn === 'function') fn(finalStart, isRange ? finalEnd : undefined);
    }
};

CommonUtil.updateDatePickerDisplay = function($picker) {
    let isRange = $picker.attr('data-is-range') === 'true';
    let startVal = $picker.attr('data-val-start') || CommonUtil.getTodayStr();
    let endVal = $picker.attr('data-val-end') || startVal;
    $picker.find('.cmm-datepicker__display').text(isRange ? (startVal + ' ~ ' + endVal) : startVal);
};

CommonUtil.setNestedState = function(proxyObj, path, val) {
    let keys = path.split('.');
    if (keys.length === 1) {
        proxyObj[keys[0]] = val;
    } else {
        proxyObj[keys[0]] = Object.assign({}, proxyObj[keys[0]], { [keys[1]]: val });
    }
};

// 화면 바깥 영역 클릭 시 달력 저장 없이 닫기
$(document).ready(function() {
    // 초기 렌더링 시 오늘 날짜 세팅
    $('.cmm-datepicker').each(function() {
        let today = CommonUtil.getTodayStr();
        if (!$(this).attr('data-val-start')) $(this).attr('data-val-start', today);
        if (!$(this).attr('data-val-end')) $(this).attr('data-val-end', today);
        CommonUtil.updateDatePickerDisplay($(this));
    });

    $(document).on('click', function() {
        $('.cmm-datepicker.is-open').removeClass('is-open');
    });
});

// 화면 바깥 영역 클릭 시 열려 있는 셀렉터 모두 닫기
$(document).ready(function() {
    $(document).on('click', function() {
        $('.cmm-selector.is-open').removeClass('is-open');
    });
});

