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
@Table(name = "survey_response", schema = "public")
public class SurveyResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "survey_id", nullable = false)
    UUID surveyId;

    @Column(name = "user_id")
    Long userId;

    @Column(name = "submitted_at", nullable = false, updatable = false)
    LocalDateTime submittedAt;

    @Column(name = "device")
    String device;

    @Column(name = "ip_address")
    String ipAddress;

    @Column(name = "\"source\"", nullable = false)
    String source;
}
