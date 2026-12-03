package com.example.companyadmin.domain.asset.entity;

import com.example.companyadmin.domain.asset.dto.UpdateAssetRequestDto;
import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(
        name = "asset",
        comment = "자산",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_asset_asset_number", columnNames = "asset_number")
        },
        indexes = {
                @Index(name = "idx_type_code_id", columnList = "type_code_id"),
                @Index(name = "idx_status_code_id", columnList = "status_code_id"),
                @Index(name = "idx_warranty_period_code_id", columnList = "warranty_period_code_id"),
                @Index(name = "idx_manager_id", columnList = "manager_id"),
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Asset extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "asset_number", comment="자산번호('AST-{연도}-{일련번호 5자리}'로 자동 채번)", nullable = false, length = 20)
    private String assetNumber;

    @Column(name = "type_code_id", comment="자산 분류 상세코드 id")
    private Long typeCodeId;

    @Column(name = "model_name", comment="모델명", nullable = false, length = 50)
    private String modelName;

    @Column(name = "manufacturer", comment="제조사", nullable = false, length = 50)
    private String manufacturer;

    @Column(name = "serial_number", comment="시리얼 번호", nullable = false, length = 50)
    private String serialNumber;

    @Column(name = "introduction_dt", comment = "도입일", nullable = false)
    private LocalDate introductionDt;

    @Column(name = "price", comment="구매 가격")
    private Long price;

    @Column(name = "status_code_id", comment="상태 상세코드 id")
    private Long statusCodeId;

    @Column(name = "store_name", comment="구매처", nullable = false, length = 50)
    private String storeName;

    @Column(name = "warranty_period_code_id", comment="보증기간 상세코드 id")
    private Long warrantyPeriodCodeId;

    @Column(name = "manager_id", comment="담당자 admin id")
    private Long managerId;

    @Column(name = "comment", comment="비고", columnDefinition = "TEXT", nullable = false)
    private String comment;

    public Asset(String assetNumber, Long typeCodeId, String modelName, String manufacturer, String serialNumber, LocalDate introductionDt, Long price, Long statusCodeId, String storeName, Long warrantyPeriodCodeId, Long managerId, String comment) {
        this.assetNumber = assetNumber;
        this.typeCodeId = typeCodeId;
        this.modelName = modelName;
        this.manufacturer = manufacturer;
        this.serialNumber = serialNumber;
        this.introductionDt = introductionDt;
        this.price = price;
        this.statusCodeId = statusCodeId;
        this.storeName = storeName;
        this.warrantyPeriodCodeId = warrantyPeriodCodeId;
        this.managerId = managerId;
        this.comment = comment;
    }

    public void update(UpdateAssetRequestDto request){
        this.modelName = request.modelName();
        this.manufacturer = request.manufacturer();
        this.price = request.price();
        this.storeName = request.storeName();
        this.warrantyPeriodCodeId = request.warrantyPeriodCodeId();
        this.comment = request.comment();
    }
}
