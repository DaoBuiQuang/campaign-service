package springapi.daohocjava.service;

import org.springframework.data.domain.Page;
import springapi.daohocjava.model.dto.request.CampaignDTO;
import springapi.daohocjava.model.dto.request.CampaignSearchDTO;
import springapi.daohocjava.model.dto.response.CampaignResponse;

import java.util.List;
import java.util.UUID;

public interface CampaignService {
    void createCampaign(CampaignDTO campaignDTO);
    void updateCampaign(UUID campaignId, CampaignDTO campaignDTO);
    void deleteCampaign(UUID campaignId);
    CampaignResponse getCampaign(UUID campaignId);
    List<CampaignResponse> getListCampaign();
    Page<CampaignResponse> searchCampaign(CampaignSearchDTO searchDTO);
    Page<CampaignResponse> getCampaignsForUser(CampaignSearchDTO searchDTO);
}