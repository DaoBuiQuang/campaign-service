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
@Table(name = "campaign_score", schema = "public")
public class CampaignScore {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "campaign_id", nullable = false)
    UUID campaignId;

    @Column(name = "user_id", nullable = false)
    Integer userId;

    @Column(name = "total_points", nullable = false)
    Integer totalPoints;

    @Column(name = "completed_actions")
    Short completedActions;

    @Column(name = "rank", nullable = false)
    Integer rank;

    @Column(name = "last_updated")
    LocalDateTime lastUpdated;
}
