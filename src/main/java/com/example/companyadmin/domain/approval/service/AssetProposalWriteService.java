package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.assetproposalwrite.CreateAssetProposalRequestDto;
import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetRequestDto;
import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto;
import com.example.companyadmin.domain.approval.entity.Proposal;
import com.example.companyadmin.global.common.PageResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AssetProposalWriteService {
    Proposal createAssetProposal(HttpServletRequest servletRequest, CreateAssetProposalRequestDto request, List<MultipartFile> files);

    PageResponse<ProposalWriteAssetResponseDto> searchAssetByProposalWrite(ProposalWriteAssetRequestDto request, Pageable pageable);

    ProposalWriteAssetResponseDto getAssetDetailByProposalWrite(Long id);
}
