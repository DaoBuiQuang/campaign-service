package springapi.daohocjava.service.impl;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import springapi.daohocjava.model.dto.request.CampaignActionDTO;
import springapi.daohocjava.service.CampaignActionService;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CampaignActionServiceImpl implements CampaignActionService {
    @Override
    public void createCampaignActionSubmission(CampaignActionDTO campaignActionDTO) {

    }
}
