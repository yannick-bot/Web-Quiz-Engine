package engine.user.service;

import engine.user.model.UserQuiz;
import engine.user.model.modelDTO.RegisterDTO;

public interface UserService {

    UserQuiz registerUser(RegisterDTO request);
}
