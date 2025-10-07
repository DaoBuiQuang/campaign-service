package springapi.daohocjava.model.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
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
@Table(name = "survey_answer", schema = "public")
public class SurveyAnswer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "response_id", nullable = false)
    UUID responseId;

    @Column(name = "question_id", nullable = false)
    UUID questionId;

    @Column(name = "option_id")
    UUID optionId;

    @Column(name = "text_answer")
    String textAnswer;

    @Column(name = "numeric_answer")
    Long numericAnswer;

    @Column(name = "date_answer")
    LocalDate dateAnswer;

    @Column(name = "file_url")
    String fileUrl;

    @Column(name = "answered_at", nullable = false)
    LocalDateTime answeredAt;
}
