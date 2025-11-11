package engine.user.repository;

import engine.user.model.UserQuiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserQuiz, Integer> {
    Optional<UserQuiz> findByEmail(String email);
}
