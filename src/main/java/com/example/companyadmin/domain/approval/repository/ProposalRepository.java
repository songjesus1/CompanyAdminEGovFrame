package com.example.companyadmin.domain.approval.repository;

import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryResponseDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalDetailResponseDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListResponseDto;
import com.example.companyadmin.domain.approval.entity.Proposal;
import com.example.companyadmin.domain.common.dto.DashBoardProposalListResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface ProposalRepository extends JpaRepository<Proposal, Long> {
    /** stat */
    @Query(
            "SELECT COUNT(p.id) " +
            "FROM Proposal p " +
            "LEFT JOIN ProposalApproval pa ON pa.id = (" +
            "    SELECT MAX(paSub.id) " +
            "    FROM ProposalApproval paSub " +
            "    WHERE paSub.proposalId = p.id" +
            ")" +
            "WHERE pa.id IS NULL "
    )
    Long getPendingProposalCount();

    @Query(
            "SELECT COUNT(p.id) " +
            "FROM Proposal p " +
            "LEFT JOIN ProposalApproval pa ON pa.id = (" +
            "    SELECT MAX(paSub.id) " +
            "    FROM ProposalApproval paSub " +
            "    WHERE paSub.proposalId = p.id" +
            ")" +
            "WHERE pa.id IS NULL AND " +
                    "p.proposalAdminUserId = :requestUserId"
    )
    Long getPendingMyProposalCount(@Param("requestUserId")Long requestUserId);

    @Query(
            "SELECT COUNT(p.id) " +
            "FROM Proposal p " +
            "LEFT JOIN CommonDetailCode dtc ON dtc.id = p.docTypeCodeId " +
            "LEFT JOIN ProposalApproval pa ON pa.id = (" +
            "    SELECT MAX(paSub.id) " +
            "    FROM ProposalApproval paSub " +
            "    WHERE paSub.proposalId = p.id" +
            ")" +
            "WHERE pa.id IS NULL AND " +
                    "dtc.detailCodeId IN ('RET', 'REP')"
    )
    Long getRepairOrReturnPlannedCount();

    /** find */
    @Query(
            "SELECT new com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalDetailResponseDto(" +
                    "p.id, " +
                    "p.docNumber, " +
                    "CAST(p.createdAt AS LocalDate), " +
                    "au.name, " +
                    "aud.detailCodeName, " +
                    "auj.detailCodeName, " +
                    "CONCAT(au.name, ' (', aud.detailCodeName, ' / ', auj.detailCodeName, ')'), " +
                    "p.title, " +
                    "p.reason, " +
                    "p.targetCompletionDt, " +
                    "p.comment, " +
                    "at.detailCodeName, " +
                    "a.modelName, " +
                    "a.serialNumber, " +
                    "a.assetNumber, " +
                    "f.originalFileName, " +
                    "f.fileSize, " +
                    "CONCAT(:fileServerUrl, '/', f.filePath, '/', f.storedFileName) " +
                    ")" +
            "FROM Proposal p " +
            "LEFT JOIN AdminUser au ON au.id = p.proposalAdminUserId " +
            "LEFT JOIN CommonDetailCode aud ON aud.id = au.departmentCodeId " +
            "LEFT JOIN CommonDetailCode auj ON auj.id = au.jobGradeCodeId " +
            "LEFT JOIN Asset a ON a.id = p.assetId " +
            "LEFT JOIN CommonDetailCode at ON at.id = a.typeCodeId " +
            "LEFT JOIN AttachFile f ON f.refId = p.id AND f.refType = 'APPROVAL' " +
            "WHERE p.id = :id"
    )
    PendingApprovalDetailResponseDto getPendingApprovalDetail(
            @Param("id")Long id,
            @Param("fileServerUrl") String fileServerUrl
    );

    /** list */
    @Query(
            "SELECT new com.example.companyadmin.domain.common.dto.DashBoardProposalListResponseDto(" +
                    "p.docNumber, " +
                    "p.title, " +
                    "au.name, " +
                    "CAST(COALESCE(pa.createdAt, p.createdAt) AS LocalDate), " +
                    "(CASE WHEN pa.id IS NULL THEN '진행중' ELSE sc.detailCodeName END)" +
                    ")" +
            "FROM Proposal p " +
            "LEFT JOIN AdminUser au ON au.id = p.proposalAdminUserId " +
            "LEFT JOIN ProposalApproval pa ON pa.id = (" +
            "    SELECT MAX(paSub.id) " +
            "    FROM ProposalApproval paSub " +
            "    WHERE paSub.proposalId = p.id" +
            ")" +
            "LEFT JOIN CommonDetailCode sc ON sc.id = pa.approvalStatusCodeId " +
            "ORDER BY p.id DESC " +
            "LIMIT 5"
    )
    List<DashBoardProposalListResponseDto> getDashBoardProposalList();

    @Query(
            "SELECT new com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListResponseDto( " +
                    "p.id, " +
                    "p.docNumber, " +
                    "p.title, " +
                    "au.name, " +
                    "aud.detailCodeName, " +
                    "COALESCE(au.name, ' (', aud.detailCodeName, ')'), " +
                    "CAST(p.createdAt AS LocalDate) " +
                    ") " +
            "FROM Proposal p " +
            "LEFT JOIN AdminUser au ON au.id = p.proposalAdminUserId " +
            "LEFT JOIN Asset a ON a.id = p.assetId " +
            "LEFT JOIN ProposalApproval pa ON pa.id = (" +
                    "    SELECT MAX(paSub.id) " +
                    "    FROM ProposalApproval paSub " +
                    "    WHERE paSub.proposalId = p.id" +
                    ")" +
            "LEFT JOIN CommonDetailCode aud ON aud.id = au.departmentCodeId " +
            "WHERE a.managerId = :requestUserId AND " +
                    "pa.id IS NULL AND " +
                    "(:docTypeCodeId = 0L OR p.docTypeCodeId = :docTypeCodeId) AND " +
                    "(:createdStartAt <= p.createdAt AND p.createdAt <= :createdEndAt) AND " +
                    "(:keyword IS NULL OR :keyword = '' " +
                    "       OR LOWER(au.name) LIKE LOWER(CONCAT('%', :keyword, '%')))"
    )
    Page<PendingApprovalListResponseDto> getPendingApprovalList(
            @Param("requestUserId")Long requestUserId,
            @Param("docTypeCodeId")Long docTypeCodeId,
            @Param("createdStartAt") LocalDateTime createdStartAt,
            @Param("createdEndAt")LocalDateTime createdEndAt,
            @Param("keyword")String keyword,
            Pageable pageable
    );

    @Query(
            "SELECT new com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryResponseDto(" +
                    "p.docNumber, " +
                    "CASE WHEN p.proposalAdminUserId = :requestUserId THEN '기안' ELSE '결재' END, " +
                    "p.title, " +
                    "au.name, " +
                    "CAST(p.createdAt AS LocalDate), " +
                    "CAST(pa.createdAt AS LocalDate), " +
                    "COALESCE(pas.detailCodeName, '진행중') " +
                    ") " +
            "FROM Proposal p " +
            "LEFT JOIN AdminUser au ON au.id = p.proposalAdminUserId " +
            "LEFT JOIN Asset a ON a.id = p.assetId " +
            "LEFT JOIN ProposalApproval pa ON pa.id = (" +
            "    SELECT MAX(paSub.id) " +
            "    FROM ProposalApproval paSub " +
            "    WHERE paSub.proposalId = p.id" +
            ") " +
            "LEFT JOIN CommonDetailCode pas ON pas.id = pa.approvalStatusCodeId " +
            "WHERE (" +
            "(:approvalTypeCodeId IS NULL AND " +
            "    (p.proposalAdminUserId = :requestUserId OR a.managerId = :requestUserId)) " +
            "OR (:approvalTypeCodeId = 'PROPOSAL' AND " +
            "    p.proposalAdminUserId = :requestUserId) " +
            "OR (:approvalTypeCodeId IS NOT NULL AND " +
            "    :approvalTypeCodeId <> 'PROPOSAL' AND " +
            "    a.managerId = :requestUserId)" +
            ") AND " +
            "(:proposalCreatedStartAt <= p.createdAt AND " +
            " p.createdAt <= :proposalCreatedEndAt) AND " +
            "(:approvalStatusCodeId IS NULL " +
            " OR (:approvalStatusCodeId = 'APPROVAL_PROGRESSING' AND pa.id IS NULL) " +
            " OR (:approvalStatusCodeId <> 'APPROVAL_PROGRESSING' AND " +
            "     pas.detailCodeId = :approvalStatusCodeId)) AND " +
            "(:keyword IS NULL OR :keyword = '' " +
            " OR LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            " OR LOWER(p.docNumber) LIKE LOWER(CONCAT('%', :keyword, '%')))"
    )
    Page<ApprovalHistoryResponseDto> getApprovalHistoryList(
            @Param("requestUserId") Long requestUserId,
            @Param("approvalTypeCodeId") String approvalTypeCodeId,
            @Param("proposalCreatedStartAt") LocalDateTime proposalCreatedStartAt,
            @Param("proposalCreatedEndAt") LocalDateTime proposalCreatedEndAt,
            @Param("approvalStatusCodeId") String approvalStatusCodeId,
            @Param("keyword") String keyword,
            Pageable pageable
    );
}
