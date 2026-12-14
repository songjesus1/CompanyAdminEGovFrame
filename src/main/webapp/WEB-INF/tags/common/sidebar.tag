<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<%-- Props: 현재 활성화된 메뉴 URL 또는 코드 --%>
<%@ attribute name="activePath" required="false" %>

<aside class="cmm-sidebar" id="cmmSidebar">
    <%-- 상단 로고 영역 --%>
    <div class="cmm-sidebar__header" onclick="location.href='/dashboard'">
        <img src="/images/logo.png" alt="스마트자산" class="cmm-sidebar__logo" />
        <text:text text="스마트자산" weight="BOLD" color="--color-title" />
    </div>

    <%-- API 응답 필터링 후 동적으로 메뉴가 그려질 영역 --%>
    <nav class="cmm-sidebar__nav" id="sidebarMenuContainer"></nav>
</aside>

<script>
$(document).ready(function() {
    let currentPath = '${empty activePath ? "" : activePath}' || window.location.pathname;

    // 프론트엔드에 미리 세팅해 두는 전체 메뉴 마스터 리스트
    // (code 값은 백엔드 /api/common/menu-list 의 data 배열에 내려오는 문자열과 매칭)
    const MASTER_MENUS = [
        {
            code: 'DASHBOARD',
            title: '대시보드',
            url: '/dashboard',
            isCommon: true,
            children: []
        },
        {
            code: 'APPROVAL',
            title: '전자결재',
            url: '/approval/write',
            isCommon: false,
            children: [
                { code: 'APPROVAL_WRITE', title: '기안문 작성', url: '/approval/write' },
                { code: 'APPROVAL_PENDING_READ',  title: '결재 대기함', url: '/approval/pending' },
                { code: 'APPROVAL_HISTORY_READ',  title: '내 기안/결재 이력', url: '/approval/history' }
            ]
        },
        {
            code: 'ASSET',
            title: '자산 관리',
            url: '/asset/my',
            isCommon: false,
            children: [
                { code: 'ASSET_MY_READ',   title: '내 보유 자산', url: '/asset/my' },
                { code: 'ASSET_ALL_READ',  title: '전체 자산 대장', url: '/asset/all' }
            ]
        },
        {
            code: 'SYSTEM',
            title: '시스템 관리',
            url: '/system/user',
            isCommon: false,
            children: [
                { code: 'USER_ROLE_MANAGE', title: '사원 및 권한 관리', url: '/system/user' },
                { code: 'COMMON_CODE_MANAGE', title: '공통코드 관리', url: '/system/code' }
            ]
        }
    ];

    // 사원 보유 메뉴 목록 API 호출 (api.js 인터셉터가 토큰 자동 첨부)
    ApiClient.request({
        url: '/api/common/menu-list',
        method: 'GET',
    }).done(function(res) {
        if (res && res.success && Array.isArray(res.data)) {
            renderSidebarMenus(res.data);
        }
    });

    // 권한이 포함된 메뉴만 필터링하여 사이드바 HTML 렌더링
    function renderSidebarMenus(allowedCodes) {
        let $container = $('#sidebarMenuContainer');
        $container.empty();

        MASTER_MENUS.forEach(function(menu) {
            // 하위 메뉴가 있는 경우, 권한이 있는 하위 메뉴만 먼저 필터링
            let permittedChildren = (menu.children || []).filter(function(child) {
                return allowedCodes.indexOf(child.code) !== -1;
            });

            // 1Depth 자체 권한이 있거나, 허용된 하위 메뉴가 1개 이상 있으면 표시
            let hasParentAuth = allowedCodes.indexOf(menu.code) !== -1;
            if (!menu.isCommon && !hasParentAuth && permittedChildren.length === 0) {
                return;
            }

            // 현재 경로와 일치하는지 활성화 여부 체크
            let isChildActive = permittedChildren.some(function(c) { return c.url === currentPath; });
            let isParentActive = (menu.url === currentPath) || isChildActive;

            let $group = $('<div class="cmm-sidebar__group"></div>');

            // 1Depth 메뉴 아이템
            let $parentItem = $('<a class="cmm-sidebar__item-1depth"></a>')
                .attr('href', permittedChildren.length > 0 ? permittedChildren[0].url : menu.url)
                .text(menu.title);

            if (isParentActive) {
                $parentItem.addClass('is-active');
            }
            $group.append($parentItem);

            // 2Depth 하위 메뉴 아이템 렌더링
            if (permittedChildren.length > 0) {
                let $subList = $('<div class="cmm-sidebar__sub-list"></div>');

                permittedChildren.forEach(function(child) {
                    let $childItem = $('<a class="cmm-sidebar__item-2depth"></a>')
                        .attr('href', child.url)
                        .text(child.title);

                    if (child.url === currentPath) {
                        $childItem.addClass('is-active');
                    }
                    $subList.append($childItem);
                });

                $group.append($subList);
            }

            $container.append($group);
        });
    }
});
</script>
