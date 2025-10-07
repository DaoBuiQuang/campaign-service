package springapi.daohocjava.service.impl;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import springapi.daohocjava.exception.AppException;
import springapi.daohocjava.exception.ErrorCode;
import springapi.daohocjava.mapper.CampaignMapper;
import springapi.daohocjava.model.dto.request.CampaignDTO;
import springapi.daohocjava.model.dto.request.CampaignSearchDTO;
import springapi.daohocjava.model.dto.response.CampaignResponse;
import springapi.daohocjava.model.entity.Campaign;
import springapi.daohocjava.model.enums.CampaignStatus;
import springapi.daohocjava.repository.CampaignRepository;
import springapi.daohocjava.service.CampaignService;
import springapi.daohocjava.validation.CampaignValidation;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CampaignServiceImpl implements CampaignService {
    CampaignValidation campaignValidation;

    CampaignRepository campaignRepository;

    CampaignMapper campaignMapper;

    @Override
    public void createCampaign(CampaignDTO campaignDTO) {
        // validate du lieu DTO (neu can)
        campaignValidation.validateCampaignDTO(campaignDTO);

        // kiem tra chien dich da ton tai chua
        if(campaignRepository.existsByTitle(campaignDTO.getTitle()))
            throw new AppException(ErrorCode.CAMPAIGN_EXISTED);

        // tao moi campaign
        Campaign campaign = campaignMapper.toCampaign(campaignDTO);
        campaign.setStatus(CampaignStatus.DRAFT.getValue());

        // luu database
        campaignRepository.save(campaign);
    }

    @Override
    public void updateCampaign(UUID campaignId, CampaignDTO campaignDTO) {
        // validate du lieu DTO (neu can)
        campaignValidation.validateCampaignDTO(campaignDTO);

        // lay ra campaign
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new AppException(ErrorCode.CAMPAIGN_NOT_FOUND));

        // kiem tra chien dich da ton tai chua
        if(!campaign.getTitle().equalsIgnoreCase(campaignDTO.getTitle())
                && campaignRepository.existsByTitle(campaignDTO.getTitle()))
            throw new AppException(ErrorCode.CAMPAIGN_EXISTED);

        // cap nhat du lieu
        campaignMapper.updateCampaign(campaign, campaignDTO);

        // luu database
        campaignRepository.save(campaign);
    }

    @Override
    public void deleteCampaign(UUID campaignId) {
        // lay ra campaign
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new AppException(ErrorCode.CAMPAIGN_NOT_FOUND));

        // chi cho phep xoa chien dich nhap
        if(!campaign.getStatus().equalsIgnoreCase(CampaignStatus.DRAFT.getValue()))
            throw new AppException(ErrorCode.CAMPAIGN_DELETE_NOT_ALLOW);

        // xoa chien dich
        campaignRepository.delete(campaign);
    }

    @Override
    public CampaignResponse getCampaign(UUID campaignId) {
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new AppException(ErrorCode.CAMPAIGN_NOT_FOUND));
        return campaignMapper.toCampaignResponse(campaign);
    }

    @Override
    public List<CampaignResponse> getListCampaign() {
        return campaignRepository.findAll()
                .stream().map(campaignMapper::toCampaignResponse)
                .toList();
    }

    @Override
    public Page<CampaignResponse> searchCampaign(CampaignSearchDTO searchDTO) {
        return campaignRepository.searchCampaign(searchDTO.getKeyword(), searchDTO.getPageable("createdAt", true))
                .map(campaignMapper::toCampaignResponse);
    }

    @Override
    public Page<CampaignResponse> getCampaignsForUser(CampaignSearchDTO searchDTO) {
        Integer userId = 1; // ✅ Tạm thời fix cứng để test
        return campaignRepository
                .getCampaignsForUser(searchDTO.getKeyword(), userId, searchDTO.getPageable("createdAt", true))
                .map(campaignMapper::toCampaignResponse);
    }

}