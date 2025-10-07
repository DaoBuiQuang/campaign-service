package springapi.daohocjava.model.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CampaignActionResponse {
    UUID id;
    UUID campaignId;
    String title;
    String description;
    Long points;
    Short order;
    Boolean isRequired;
    LocalDateTime createdAt;
}
