package engine.userQuizCompletion.repository;

import engine.user.model.UserQuiz;
import engine.userQuizCompletion.model.UserQuizCompletion;
import engine.userQuizCompletion.model.UserQuizCompletionId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserQuizCompletionRepository extends JpaRepository<UserQuizCompletion, UserQuizCompletionId> {
    Page<UserQuizCompletion> findByUser(UserQuiz authenticatedUser, Pageable pageable);
}
