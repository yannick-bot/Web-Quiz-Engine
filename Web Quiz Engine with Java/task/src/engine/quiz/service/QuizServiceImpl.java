package engine.quiz.service;

import engine.quiz.exceptions.QuizNotFoundException;
import engine.quiz.model.Quiz;
import engine.quiz.model.modelDTO.CreateQuizDTO;
import engine.quiz.model.modelDTO.GetQuizDTO;
import engine.quiz.model.modelDTO.QuizAnswerDTO;
import engine.quiz.model.modelDTO.SolveQuizDTO;
import engine.quiz.repository.QuizRepository;
import engine.user.model.UserQuiz;
import engine.userQuizCompletion.model.UserQuizCompletion;
import engine.userQuizCompletion.model.UserQuizCompletionId;
import engine.userQuizCompletion.repository.UserQuizCompletionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;

@Service
public class QuizServiceImpl implements QuizService{

    private QuizRepository quizRepository;
    private UserQuizCompletionRepository userQuizCompletionRepository;
    private ModelMapper modelMapper;

    public QuizServiceImpl(
            QuizRepository quizRepository,
            UserQuizCompletionRepository userQuizCompletionRepository,
            ModelMapper modelMapper
    ) {
        this.quizRepository = quizRepository;
        this.userQuizCompletionRepository = userQuizCompletionRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public QuizAnswerDTO solveQuiz(int answer) {
        if (answer == 2) {
            return new QuizAnswerDTO(true, "Congratulations, you're right!");
        } else {
            return new QuizAnswerDTO(false, "Wrong answer! Please, try again.");
        }
    }

    @Override
    public Quiz createQuiz(CreateQuizDTO createQuizDTO, Authentication auth) {
        Quiz quiz = modelMapper.map(createQuizDTO, Quiz.class);
        quiz.setUser((UserQuiz) auth.getPrincipal());
        return quizRepository.save(quiz);
    }

    @Override
    public GetQuizDTO getQuiz(int id) {
        Quiz quiz = quizRepository.findById(id).orElseThrow(
                () -> new QuizNotFoundException("Quiz with id " + id + " not found")
        );

        return modelMapper.map(quiz, GetQuizDTO.class);
    }

    @Override
    public Page<GetQuizDTO> getQuizzes(int page) {

        Pageable pageable = PageRequest.of(page, 10);
        Page<Quiz> quizPage = quizRepository.findAll(pageable);


        return quizPage.map(quiz -> modelMapper.map(quiz, GetQuizDTO.class));
    }

    @Override
    public QuizAnswerDTO solveQuizz(
            int id,
            SolveQuizDTO answer,
            Authentication auth
    ) {
        Quiz quiz = quizRepository.findById(id).orElseThrow(
                () -> new QuizNotFoundException("Quiz with id " + id + " not found")
        );

        UserQuiz authenticatedUser = (UserQuiz) auth.getPrincipal();

        if (new HashSet<>(quiz.getAnswer()).equals(new HashSet<>(answer.getAnswer()))) {
            // créer un nouvel enregistrement de completion du quiz
            UserQuizCompletion userQuizCompletion = new UserQuizCompletion();
            userQuizCompletion.setUser(authenticatedUser);
            userQuizCompletion.setQuiz(quiz);
            userQuizCompletion.setCompletedAt(LocalDateTime.now());

            userQuizCompletionRepository.save(userQuizCompletion);
            return new QuizAnswerDTO(true, "Congratulations, you're right!");
        }
        else {
            return new QuizAnswerDTO(false, "Wrong answer! Please, try again.");
        }
    }

    @Override
    public void deleteQuiz(int id, Authentication auth) {
        Quiz quiz = quizRepository.findById(id).orElseThrow(
                () -> new QuizNotFoundException("Quiz with id " + id + " not found")
        );

        UserQuiz user = (UserQuiz) auth.getPrincipal();
        if (!user.getEmail().equals(quiz.getUser().getEmail())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You don't have permission to delete this quiz");
        }

        quizRepository.delete(quiz);
    }

}
