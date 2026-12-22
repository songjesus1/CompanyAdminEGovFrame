<%@ tag language="java" pageEncoding="UTF-8" %>
<%@ taglib prefix="text" tagdir="/WEB-INF/tags/common/text" %>
<%@ taglib prefix="input" tagdir="/WEB-INF/tags/common/input" %>
<%@ taglib prefix="button" tagdir="/WEB-INF/tags/common/button" %>
<%@ taglib prefix="dialog" tagdir="/WEB-INF/tags/common/dialog" %>
<%@ tag import="com.example.companyadmin.global.common.CommonCodeUtils" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="assetTypeGroupCode" value="<%= CommonCodeUtils.ASSET_TYPE_GROUP_CODE %>" />
<c:set var="assetStatusGroupCode" value="<%= CommonCodeUtils.ASSET_STATUS_GROUP_CODE %>" />
<c:set var="warrantyPeriodGroupCode" value="<%= CommonCodeUtils.WARRANTY_PERIOD_GROUP_CODE %>" />

<dialog:customDialog
        title="자산 정보 수정"
        bindOpen="modifyTargetAssetId"
        onClose="AllAssetPage.closeModifyAssetModal()">
        <div style="display: flex; flex-direction: column;">
            <div style="display: flex; gap: 10px; padding: 10px;">
                <%-- 자산 분류 ~ 구매 가격 --%>
                <div style="display: flex; flex-direction: column; gap: 10px; flex: 1;">
                    <div class="horizontalInput">
                        <text:text
                            text="자산 분류"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:selector
                            placeholder="자산 분류를 선택하세요"
                            valueField="id"
                            labelField="detailCodeName"
                            bindOptions="assetModifyModalCodeList.${assetTypeGroupCode}"
                            bindValue="assetInfo.typeCodeId"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="true"
                            onSelect="" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="모델명"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:textfield
                            componentSize="SMALL"
                            type="text"
                            value=""
                            bindValue="assetInfo.modelName"
                            placeholder="모델명을 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetModifyModal.handleInputAssetInfo('modelName', this.value)" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="제조사"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:textfield
                            componentSize="SMALL"
                            type="text"
                            value=""
                            bindValue="assetInfo.manufacturer"
                            placeholder="제조사를 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetModifyModal.handleInputAssetInfo('manufacturer', this.value)" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="시리얼 번호"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:textfield
                            componentSize="SMALL"
                            type="text"
                            value=""
                            bindValue="assetInfo.serialNumber"
                            placeholder="시리얼 번호를 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="true"
                            onInput="" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="도입일"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:datepicker
                            isRange="false"
                            bindStart="assetInfo.introductionDt"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="true"
                            onSave="" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="구매 가격"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:textfield
                            componentSize="SMALL"
                            type="number"
                            value=""
                            bindValue="assetInfo.price"
                            placeholder="구매 가격을 입력하세요"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            bindError="isPriceError"
                            errorText="구매 가격은 1000원 이상이어야 합니다"
                            onInput="AssetModifyModal.handleInputAssetInfo('price', this.value)" />
                    </div>
                </div>
                <%-- 현재 상태 ~ 비고 --%>
                <div style="display: flex; flex-direction: column; gap: 10px; flex: 1;">
                    <div class="horizontalInput">
                        <text:text
                            text="현재 상태"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:selector
                            placeholder="자산 상태를 선택하세요"
                            valueField="id"
                            labelField="detailCodeName"
                            bindOptions="assetModifyModalCodeList.${assetStatusGroupCode}"
                            bindValue="assetInfo.statusCodeId"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="true"
                            onSelect="" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="구매처"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:textfield
                            componentSize="SMALL"
                            type="text"
                            value=""
                            bindValue="assetInfo.storeName"
                            placeholder="구매처를 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetModifyModal.handleInputAssetInfo('storeName', this.value)" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="보증 기간"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:selector
                            placeholder="보증 기간을 선택하세요"
                            valueField="id"
                            labelField="detailCodeName"
                            bindOptions="assetModifyModalCodeList.${warrantyPeriodGroupCode}"
                            bindValue="assetInfo.warrantyPeriodCodeId"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onSelect="AssetModifyModal.onSelectWarrantyPeriod" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="현재 사용자"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <text:text
                            text=""
                            bindText="assetInfo.currentUser" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="비고"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:textBox
                            value=""
                            bindValue="assetInfo.comment"
                            placeholder="비고를 입력하세요"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetModifyModal.handleInputAssetInfo('comment', this.value)" />
                    </div>
                </div>
            </div>
            <%-- 버튼 리스트 --%>
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="취소"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="AllAssetPage.closeModifyAssetModal()" />
                <button:primarybutton
                    text="수정 저장"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    bindDisabled="isValid"
                    onClick="AllAssetPage.createAsset()" />
            </div>
        </div>
</dialog:customDialog>