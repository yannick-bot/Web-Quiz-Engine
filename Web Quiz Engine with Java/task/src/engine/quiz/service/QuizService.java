package engine.quiz.service;

import engine.quiz.model.Quiz;
import engine.quiz.model.modelDTO.CreateQuizDTO;
import engine.quiz.model.modelDTO.GetQuizDTO;
import engine.quiz.model.modelDTO.QuizAnswerDTO;
import engine.quiz.model.modelDTO.SolveQuizDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.UUID;

public interface QuizService {
    QuizAnswerDTO solveQuiz(int answer);

    Quiz createQuiz(@Valid CreateQuizDTO createQuizDTO, Authentication auth);

    GetQuizDTO getQuiz(int id);

    Page<GetQuizDTO> getQuizzes(int page);

    QuizAnswerDTO solveQuizz(int id, SolveQuizDTO answer, Authentication auth);

    void deleteQuiz(int id, Authentication auth);

}
