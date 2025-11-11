package engine.userQuizCompletion.service;

import engine.quiz.model.modelDTO.GetQuizDTO;
import engine.userQuizCompletion.model.modelDTO.GetCompletedQuizDTO;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;

public interface UserQuizCompletionService {
    Page<GetCompletedQuizDTO> getUserCompletedQuizzes(int page, Authentication auth);
}
