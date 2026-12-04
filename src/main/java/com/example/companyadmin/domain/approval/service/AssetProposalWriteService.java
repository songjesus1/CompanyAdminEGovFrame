package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.CreateAssetProposalRequestDto;
import com.example.companyadmin.domain.approval.dto.ProposalWriteAssetRequestDto;
import com.example.companyadmin.domain.approval.dto.ProposalWriteAssetResponseDto;
import com.example.companyadmin.domain.approval.entity.Proposal;
import com.example.companyadmin.global.common.PageResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AssetProposalWriteService {
    Proposal createAssetProposal(HttpServletRequest servletRequest, CreateAssetProposalRequestDto request, List<MultipartFile> files);

    PageResponse<ProposalWriteAssetResponseDto> searchAssetByProposalWrite(ProposalWriteAssetRequestDto request, Pageable pageable);
}
