<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>

<div style="display:flex; gap: 10px;">
    <div class="grayOutlineSection" style="width: 150px;">
        <text:text
            text="총 보유 자산"
            weight="BOLD"
            textSize="16" />
        <text:text
            text=""
            bindText="assetStat.totalHavingAsset"
            weight="BOLD"
            color="--color-title"
            textSize="20" />
    </div>
    <div class="grayOutlineSection" style="width: 150px;">
        <text:text
            text="최근 지급일"
            weight="BOLD"
            textSize="16" />
        <text:text
            text=""
            bindText="assetStat.recentPaymentDate"
            weight="BOLD"
            color="--color-title"
            textSize="20" />
    </div>
</div>