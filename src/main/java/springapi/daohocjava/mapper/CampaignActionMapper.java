package springapi.daohocjava.mapper;

import org.mapstruct.Mapper;
import springapi.daohocjava.model.dto.response.CampaignActionResponse;
import springapi.daohocjava.model.entity.CampaignAction;

@Mapper(componentModel = "spring", uses = DateMapper.class)
public interface CampaignActionMapper {
    CampaignActionResponse toResponse(CampaignAction action);
}
