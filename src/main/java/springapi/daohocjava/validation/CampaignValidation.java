package springapi.daohocjava.validation;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import springapi.daohocjava.model.dto.request.CampaignDTO;


@Component
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class CampaignValidation {
    public void validateCampaignDTO(CampaignDTO campaignDTO) {

    }
}
