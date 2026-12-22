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
        title="신규 자산 등록"
        bindOpen="isCreateAssetOpen"
        onClose="AllAssetPage.closeCreateAssetModal()">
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
                            bindOptions="assetCreateModalCodeList.${assetTypeGroupCode}"
                            bindValue="typeCodeId"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onSelect="AssetCreateModal.onSelectAssetType" />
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
                            placeholder="모델명을 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetCreateModal.handleInput('modelName', this.value)" />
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
                            placeholder="제조사를 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetCreateModal.handleInput('manufacturer', this.value)" />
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
                            placeholder="시리얼 번호를 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetCreateModal.handleInput('serialNumber', this.value)" />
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
                            bindStart="introductionDt"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onSave="AssetCreateModal.onDateChange" />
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
                            placeholder="구매 가격을 입력하세요"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            bindError="isPriceError"
                            errorText="구매 가격은 1000원 이상이어야 합니다"
                            onInput="AssetCreateModal.handleInput('price', this.value)" />
                    </div>
                </div>
                <%-- 최초 상태 ~ 비고 --%>
                <div style="display: flex; flex-direction: column; gap: 10px; flex: 1;">
                    <div class="horizontalInput">
                        <text:text
                            text="최초 상태"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <input:selector
                            placeholder="자산 상태를 선택하세요"
                            valueField="id"
                            labelField="detailCodeName"
                            bindOptions="assetCreateModalCodeList.${assetStatusGroupCode}"
                            bindValue="statusCodeId"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onSelect="AssetCreateModal.onSelectAssetStatus" />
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
                            placeholder="구매처를 입력하세요"
                            maxLength="50"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetCreateModal.handleInput('storeName', this.value)" />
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
                            bindOptions="assetCreateModalCodeList.${warrantyPeriodGroupCode}"
                            bindValue="warrantyPeriodCodeId"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onSelect="AssetCreateModal.onSelectWarrantyPeriod" />
                    </div>
                    <div class="horizontalInput">
                        <text:text
                            text="담당자"
                            weight="BOLD"
                            color="black"
                            textSize="16"
                            sizeType="FIX_SIZE"
                            fixWidth="80" />
                        <div class="verticalInput" style="gap: 10px;">
                            <div class="horizontalInput">
                                <input:textfield
                                    componentSize="SMALL"
                                    type="text"
                                    value=""
                                    placeholder="검색할 담당자를 입력하세요"
                                    sizeType="FIX_SIZE"
                                    fixWidth="190"
                                    disabled="false"
                                    onInput="AssetCreateModal.handleInput('managerKeyword', this.value)" />
                                <div style="flex: 1;">
                                    <button:primarybutton
                                        text="검색"
                                        componentSize="SMALL"
                                        sizeType="FILL_MAX_SIZE"
                                        disabled="false"
                                        onClick="AllAssetPage.getManagerAdminList()" />
                                </div>
                            </div>
                            <input:selector
                                placeholder="담당자를 선택하세요"
                                valueField="id"
                                labelField="name"
                                bindOptions="managerAdminList"
                                bindValue="managerId"
                                sizeType="FIX_SIZE"
                                fixWidth="250"
                                disabled="false"
                                onSelect="AssetCreateModal.onSelectManager" />
                        </div>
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
                            bindValue="comment"
                            placeholder="비고를 입력하세요"
                            sizeType="FIX_SIZE"
                            fixWidth="250"
                            disabled="false"
                            onInput="AssetCreateModal.handleInput('comment', this.value)" />
                    </div>
                </div>
            </div>
            <div style="height: 120px;"></div>
            <%-- 버튼 리스트 --%>
            <div class="horizontalButtonList">
                <button:outlinedButton
                    text="취소"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    disabled="false"
                    onClick="AllAssetPage.closeCreateAssetModal()" />
                <button:primarybutton
                    text="등록"
                    componentSize="MEDIUM"
                    sizeType="FIX_SIZE"
                    fixWidth="100"
                    bindDisabled="isValid"
                    onClick="AllAssetPage.createAsset()" />
            </div>
        </div>
</dialog:customDialog>