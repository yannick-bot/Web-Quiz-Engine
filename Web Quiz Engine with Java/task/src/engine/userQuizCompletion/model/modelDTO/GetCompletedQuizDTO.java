package engine.userQuizCompletion.model.modelDTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetCompletedQuizDTO {
    private Integer id;
    private LocalDateTime completedAt;
}
