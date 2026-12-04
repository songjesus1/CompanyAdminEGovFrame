package com.example.companyadmin.domain.asset.entity;

import com.example.companyadmin.domain.asset.dto.UpdateAssetRequestDto;
import com.example.companyadmin.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

import java.time.LocalDate;

@Entity
@Comment("자산")
@Table(
        name = "asset",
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

    @Comment("자산번호('AST-{연도}-{일련번호 5자리}'로 자동 채번)")
    @Column(name = "asset_number", nullable = false, length = 20)
    private String assetNumber;

    @Comment("자산 분류 상세코드 id")
    @Column(name = "type_code_id")
    private Long typeCodeId;

    @Comment("모델명")
    @Column(name = "model_name", nullable = false, length = 50)
    private String modelName;

    @Comment("제조사")
    @Column(name = "manufacturer", nullable = false, length = 50)
    private String manufacturer;

    @Comment("시리얼 번호")
    @Column(name = "serial_number", nullable = false, length = 50)
    private String serialNumber;

    @Comment("도입일")
    @Column(name = "introduction_dt", nullable = false)
    private LocalDate introductionDt;

    @Comment("구매 가격")
    @Column(name = "price")
    private Long price;

    @Comment("상태 상세코드 id")
    @Column(name = "status_code_id")
    private Long statusCodeId;

    @Comment("구매처")
    @Column(name = "store_name", nullable = false, length = 50)
    private String storeName;

    @Comment("보증기간 상세코드 id")
    @Column(name = "warranty_period_code_id")
    private Long warrantyPeriodCodeId;

    @Comment("담당자 admin id")
    @Column(name = "manager_id")
    private Long managerId;

    @Comment("비고")
    @Column(name = "comment", columnDefinition = "TEXT", nullable = false)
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
