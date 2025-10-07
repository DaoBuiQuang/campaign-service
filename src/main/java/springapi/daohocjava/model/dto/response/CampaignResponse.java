package springapi.daohocjava.model.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CampaignResponse {
    UUID id;
    String description;
    String status;
    LocalDateTime startDate;
    LocalDateTime endDate;

    private List<CampaignActionResponse> campaignAction;
    Boolean success;
}
