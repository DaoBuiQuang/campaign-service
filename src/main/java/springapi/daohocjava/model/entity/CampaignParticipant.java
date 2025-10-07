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
@Table(name = "campaign_participant", schema = "public")
public class CampaignParticipant {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "campaign_id", nullable = false)
    UUID campaignId;

    @Column(name = "user_id", nullable = false)
    Integer userId;

    @Column(name = "status", nullable = false)
    String status;

    @Column(name = "join_date", nullable = false, updatable = false)
    LocalDateTime joinDate;

    @Column(name = "completed_at")
    LocalDateTime completedAt;

    @Column(name = "total_points")
    Integer totalPoints;
}
