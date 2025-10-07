package springapi.daohocjava.model.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "campaign_action_submission", schema = "public")
public class CampaignActionSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "participant_id", nullable = false)
    UUID participantId;

    @Column(name = "campaign_action_id", nullable = false)
    UUID campaignActionId;

    @Column(name = "description")
    String description;

    @Column(name = "image_url")
    String imageUrl;

    @Column(name = "status", nullable = false)
    String status;

    @Column(name = "submitted_at", nullable = false, updatable = false)
    LocalDateTime submittedAt;
}
