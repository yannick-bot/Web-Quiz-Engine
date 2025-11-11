package engine.userQuizCompletion.service;

import engine.user.model.UserQuiz;
import engine.userQuizCompletion.model.UserQuizCompletion;
import engine.userQuizCompletion.model.modelDTO.GetCompletedQuizDTO;
import engine.userQuizCompletion.repository.UserQuizCompletionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserQuizCompletionServiceImpl implements UserQuizCompletionService {

    private UserQuizCompletionRepository userQuizCompletionRepository;
    private ModelMapper modelMapper;

    public UserQuizCompletionServiceImpl(
            UserQuizCompletionRepository userQuizCompletionRepository,
            ModelMapper modelMapper
    ) {
        this.userQuizCompletionRepository = userQuizCompletionRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public Page<GetCompletedQuizDTO> getUserCompletedQuizzes (
            int page,
            Authentication auth
    ) {


        UserQuiz authenticatedUser = (UserQuiz) auth.getPrincipal();

        Sort sortByCompletedAt = Sort.by(Sort.Direction.DESC, "completedAt");
        Pageable pageable = PageRequest.of(page, 10, sortByCompletedAt);
        Page<UserQuizCompletion> userQuizCompletionPage =
                userQuizCompletionRepository.findByUser(authenticatedUser, pageable);

        return userQuizCompletionPage.map(completedQuizPage ->
                modelMapper.map(completedQuizPage, GetCompletedQuizDTO.class));

    }
}
