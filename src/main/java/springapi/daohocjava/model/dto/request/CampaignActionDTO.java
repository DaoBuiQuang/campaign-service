package springapi.daohocjava.model.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CampaignActionDTO {
    UUID participantId;
    UUID campaignActionId;
    String description;
    String imageUrl;
    String status;
    LocalDateTime submittedAt;
}
