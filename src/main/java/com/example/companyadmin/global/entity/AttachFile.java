package com.example.companyadmin.global.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "attach_file",
        comment = "공통 첨부파일",
        indexes = {
                @Index(name = "idx_attach_file_ref", columnList = "ref_type, ref_id")
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AttachFile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ref_type", comment = "참조 도메인 타입 (PROPOSAL, ASSET 등)", nullable = false, length = 30)
    private String refType;

    @Column(name = "ref_id", comment = "참조 대상 PK", nullable = false)
    private Long refId;

    @Column(name = "original_file_name", comment = "원본 파일명", nullable = false, length = 255)
    private String originalFileName;

    @Column(name = "stored_file_name", comment = "서버 저장 UUID 파일명", nullable = false, length = 255)
    private String storedFileName;

    @Column(name = "file_path", comment = "저장 경로", nullable = false, length = 500)
    private String filePath;

    @Column(name = "file_size", comment = "파일 크기(Byte)", nullable = false)
    private Long fileSize;

    @Column(name = "file_ext", comment = "파일 확장자", length = 20)
    private String fileExt;

    @Builder
    public AttachFile(String refType, Long refId, String originalFileName,
                      String storedFileName, String filePath, Long fileSize, String fileExt) {
        this.refType = refType;
        this.refId = refId;
        this.originalFileName = originalFileName;
        this.storedFileName = storedFileName;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.fileExt = fileExt;
    }
}

