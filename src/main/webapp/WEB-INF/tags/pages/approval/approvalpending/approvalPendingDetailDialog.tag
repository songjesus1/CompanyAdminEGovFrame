<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="file" tagdir="/WEB-INF/tags/common/file" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>

<dialog:customDialog
        title="결재 문서 상세 정보"
        bindOpen="targetApprovalPendingId"
        onClose="ApprovalPendingPage.closeApprovalPendingDetailModal()">
        <div style="display: flex; flex-direction: column;">
            <div style="display: flex; flex-direction: column; gap: 10px; padding: 10px;">
                <div class="grayOutlineSection">
                    <text:text
                        text="문서 기본 정보"
                        weight="BOLD"
                        textSize="16" />
                    <div class="horizontalInput">
                        <text:text
                            text="문서 번호"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.docNumber" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="기안일"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.createdAt" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="기안자"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.proposalAdmin" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="문서 종류"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.title" />
                    </div>
                </div>
                <div class="grayOutlineSection">
                    <text:text
                        text="신청 상세 내용"
                        weight="BOLD"
                        textSize="16" />
                    <div class="horizontalInput">
                        <text:text
                            text="제목"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.title" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="신청 사유"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.reason" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="수령 희망일"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.targetCompletionDt" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="비고"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.comment" />
                    </div>
                </div>
                <div class="grayOutlineSection">
                    <text:text
                        text="대상 자산"
                        weight="BOLD"
                        textSize="16" />
                    <div class="horizontalInput">
                        <text:text
                            text="분류"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.assetType" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="모델명"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.assetModelName" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="시리얼 번호"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.assetSerialNumber" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="자산 번호"
                            weight="BOLD"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="approvalPendingDetail.assetNumber" />
                    </div>
                </div>
                <div class="grayOutlineSection">
                    <text:text
                        text="첨부파일"
                        weight="BOLD"
                        textSize="16" />
                    <file:fileDownloadItem
                        bindFile="approvalPendingDetail"
                        onClick="ApprovalPendingPage.downloadAttachFile(this)" />
                </div>
            </div>
            <%-- 버튼 리스트 --%>
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="닫기"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalPendingPage.closeApprovalPendingDetailModal()" />
                <button:outlinedButton
                    text="반려"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    borderColor="red"
                    textColor="red"
                    onClick="ApprovalPendingPage.rejectPendingDocForSingle()" />
                <button:primarybutton
                    text="승인"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="ApprovalPendingPage.approvalPendingDocForSingle()" />
            </div>
        </div>
</dialog:customDialog>