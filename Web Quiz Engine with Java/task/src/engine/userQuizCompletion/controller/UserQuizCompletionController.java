package engine.userQuizCompletion.controller;

import engine.quiz.model.modelDTO.GetQuizDTO;
import engine.userQuizCompletion.model.modelDTO.GetCompletedQuizDTO;
import engine.userQuizCompletion.service.UserQuizCompletionService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserQuizCompletionController {

    private UserQuizCompletionService userQuizCompletionService;

    public UserQuizCompletionController(UserQuizCompletionService userQuizCompletionService) {
        this.userQuizCompletionService = userQuizCompletionService;
    }

    @GetMapping("/quizzes/completed")
    public ResponseEntity<Page<GetCompletedQuizDTO>> getUserCompletedQuizzes(
            @RequestParam(defaultValue = "0") int page,
            Authentication auth
    ) {
        return ResponseEntity.ok(userQuizCompletionService.getUserCompletedQuizzes(page, auth));
    }
}
