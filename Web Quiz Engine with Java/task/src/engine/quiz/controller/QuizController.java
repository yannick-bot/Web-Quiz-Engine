package engine.quiz.controller;

import engine.quiz.model.Quiz;
import engine.quiz.model.modelDTO.CreateQuizDTO;
import engine.quiz.model.modelDTO.GetQuizDTO;
import engine.quiz.model.modelDTO.QuizAnswerDTO;
import engine.quiz.model.modelDTO.SolveQuizDTO;
import engine.quiz.service.QuizService;
import engine.user.model.UserQuiz;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class QuizController {

    private QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/quiz")
    public ResponseEntity<Quiz> getAll() {
        return ResponseEntity.ok(new Quiz(
                1,
                "The Java Logo",
                "What is depicted on the Java logo?",
                List.of("Robot","Tea leaf","Cup of coffee","Bug"),
                List.of(2),
                new UserQuiz(1, "yann@gmail.com", "yannPass25", List.of(), List.of()),
                List.of()
                ));
    }

    @PostMapping("/quiz")
    public ResponseEntity<QuizAnswerDTO> solveQuiz(@RequestParam int answer) {
        return ResponseEntity.ok(quizService.solveQuiz(answer));
    }

    @PostMapping("/quizzes")
    public ResponseEntity<Quiz> createQuiz(
            @RequestBody @Valid CreateQuizDTO createQuizDTO,
            Authentication auth
    ) {
        Quiz quiz = quizService.createQuiz(createQuizDTO, auth);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("/api/quizzes/" + quiz.getId()));
        return new ResponseEntity<>(quiz, headers, HttpStatus.OK);

    }

    @GetMapping("/quizzes/{id}")
    public ResponseEntity<GetQuizDTO> getQuiz(@PathVariable int id) {
        return ResponseEntity.ok(quizService.getQuiz(id));
    }

    @GetMapping("/quizzes")
    public ResponseEntity<Page<GetQuizDTO>> getQuizzes(
            @RequestParam(defaultValue = "0") int page
          //  @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(quizService.getQuizzes(page));
    }


    @PostMapping("/quizzes/{id}/solve")
    public ResponseEntity<QuizAnswerDTO> solveQuizz(
            @PathVariable int id,
            @RequestBody SolveQuizDTO answer,
            Authentication auth
    ) {
        return ResponseEntity.ok(quizService.solveQuizz(id, answer, auth));
    }

    @DeleteMapping("/quizzes/{id}")
    public ResponseEntity<?> deleteQuiz(@PathVariable int id, Authentication auth) {
        quizService.deleteQuiz(id, auth);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
