package com.example.companyadmin.global.common;

import com.example.companyadmin.global.entity.AttachFile;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Slf4j
@Component
public class FileStorageService {

    private final String baseUploadDir;

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(
            "jpg", "jpeg", "png", "gif", "pdf", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "hwp", "hwpx", "zip"
    );

    public FileStorageService(@Value("${file.upload-dir}") String baseUploadDir) {
        this.baseUploadDir = baseUploadDir;
    }

    // 다중 파일 저장
    public List<AttachFile> storeFiles(List<MultipartFile> multipartFiles, String subFolder, String refType, Long refId) {
        if (multipartFiles == null || multipartFiles.isEmpty()) {
            return List.of();
        }
        return multipartFiles.stream()
                .filter(file -> file != null && !file.isEmpty())
                .map(file -> storeFile(file, subFolder, refType, refId))
                .toList();
    }

    // 단일 파일 저장
    public AttachFile storeFile(MultipartFile file, String subFolder, String refType, Long refId) {
        String originalFileName = file.getOriginalFilename();
        if (!StringUtils.hasText(originalFileName)) {
            throw new CustomException(ErrorCode.INVALID_INPUT_VALUE);
        }

        // 확장자 검증
        String ext = extractExtension(originalFileName).toLowerCase();
        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            log.warn("허용되지 않은 파일 확장자 업로드 시도: {}", originalFileName);
            throw new CustomException(ErrorCode.INVALID_INPUT_VALUE);
        }

        // 개별 폴더 + 날짜별 하위 경로 조합 (예: approval/2026/12/03)
        String datePath = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String relativePath = StringUtils.hasText(subFolder)
                ? subFolder + "/" + datePath
                : datePath;

        // 실제 디스크 전체 경로
        Path targetDir = Paths.get(baseUploadDir, relativePath).toAbsolutePath().normalize();

        // 경로 조작 공격(Path Traversal, 예: "../") 방어
        if (!targetDir.startsWith(Paths.get(baseUploadDir).toAbsolutePath().normalize())) {
            throw new CustomException(ErrorCode.INVALID_INPUT_VALUE);
        }

        try {
            Files.createDirectories(targetDir);

            String storedFileName = UUID.randomUUID() + "." + ext;
            Path targetLocation = targetDir.resolve(storedFileName);
            file.transferTo(targetLocation.toFile());

            return AttachFile.builder()
                    .refType(refType)
                    .refId(refId)
                    .originalFileName(originalFileName)
                    .storedFileName(storedFileName)
                    .filePath(relativePath) // DB에는 baseUploadDir 제외한 상대 경로 저장
                    .fileSize(file.getSize())
                    .fileExt(ext)
                    .build();

        } catch (IOException e) {
            log.error("파일 저장 중 오류 발생: {}", originalFileName, e);
            throw new RuntimeException("파일 저장에 실패했습니다.", e);
        }
    }

    private String extractExtension(String fileName) {
        int pos = fileName.lastIndexOf(".");
        return (pos != -1) ? fileName.substring(pos + 1) : "";
    }
}

