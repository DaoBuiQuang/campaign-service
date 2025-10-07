package springapi.daohocjava.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import springapi.daohocjava.model.dto.request.CampaignDTO;
import springapi.daohocjava.model.dto.response.CampaignResponse;
import springapi.daohocjava.model.entity.Campaign;

@Mapper(componentModel = "spring",uses = {DateMapper.class, CampaignActionMapper.class})
public interface CampaignMapper {
    Campaign toCampaign(CampaignDTO campaignDTO);
    void updateCampaign(@MappingTarget Campaign campaign, CampaignDTO campaignDTO);
    CampaignResponse toCampaignResponse(Campaign campaign);
}
