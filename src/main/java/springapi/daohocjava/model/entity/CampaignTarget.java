package springapi.daohocjava.model.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "campaign_target", schema = "public")
public class CampaignTarget {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "campaign_id", nullable = false)
    UUID campaignId;

    @Column(name = "target_type", nullable = false)
    String targetType;

    @Column(name = "targer_id")
    String targerId;

    @Column(name = "is_required")
    Boolean isRequired;
}
