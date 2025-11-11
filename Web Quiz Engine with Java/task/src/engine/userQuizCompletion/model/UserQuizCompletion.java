package engine.userQuizCompletion.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import engine.quiz.model.Quiz;
import engine.user.model.UserQuiz;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserQuizCompletion {

   /*
    CLE PRIMAIRE COMPOSITE (USER_ID et QUIZ_ID).
    NE PERMET PAS AU MÊME USER DE RESOUDRE LE MÊME QUIZ PLUSIEURS FOIS.
    JPA FAIT UN MERGE AU LIEU DE CREER UN NOUVEL ENREGISTREMENT.

    @EmbeddedId
    private UserQuizCompletionId id = new UserQuizCompletionId();

    */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    /*
     UTILISE DANS LE CADRE DE LA CLE COMPOSITE :
     @MapsId("userId")

    */
    @JsonBackReference
    @JoinColumn(name = "user_id")
    private UserQuiz user;

    @ManyToOne
    /*
     UTILISE DANS LE CADRE DE LA CLE COMPOSITE :
    @MapsId("quizId")

    */
    @JsonBackReference
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private LocalDateTime completedAt;

}
