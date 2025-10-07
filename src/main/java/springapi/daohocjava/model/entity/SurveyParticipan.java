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
@Table(name = "survey_participant", schema = "public")
public class SurveyParticipan {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "survey_id", nullable = false)
    UUID surveyId;

    @Column(name = "user_id", nullable = false)
    Long userId;

    @Column(name = "status", nullable = false)
    String status;

    @Column(name = "invited_at", nullable = false, updatable = false)
    LocalDateTime invitedAt;

    @Column(name = "responded_at")
    LocalDateTime respondedAt;

    @Column(name = "expired_at")
    LocalDateTime expiredAt;
}
