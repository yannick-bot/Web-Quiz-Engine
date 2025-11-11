package engine.userQuizCompletion.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserQuizCompletionId {
    private Integer userId;
    private Integer quizId;
}
