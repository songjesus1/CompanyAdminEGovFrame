package com.example.companyadmin.global.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

@Entity
@Comment("공통 첨부파일")
@Table(
        name = "attach_file",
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

    @Comment("참조 도메인 타입 (PROPOSAL, ASSET 등)")
    @Column(name = "ref_type", nullable = false, length = 30)
    private String refType;

    @Comment("참조 대상 PK")
    @Column(name = "ref_id", nullable = false)
    private Long refId;

    @Comment("원본 파일명")
    @Column(name = "original_file_name", nullable = false, length = 255)
    private String originalFileName;

    @Comment("서버 저장 UUID 파일명")
    @Column(name = "stored_file_name", nullable = false, length = 255)
    private String storedFileName;

    @Comment("저장 경로")
    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;

    @Comment("파일 크기(Byte)")
    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @Comment("파일 확장자")
    @Column(name = "file_ext", length = 20)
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

