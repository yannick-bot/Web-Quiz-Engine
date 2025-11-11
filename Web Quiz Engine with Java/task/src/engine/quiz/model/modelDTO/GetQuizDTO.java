package engine.quiz.model.modelDTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetQuizDTO {
    @JsonProperty("id")
    private int id;
    private String title;
    private String text;
    private List<String> options;
}
