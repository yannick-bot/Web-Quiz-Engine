package engine.user.service;

import engine.user.model.UserQuiz;
import engine.user.model.modelDTO.RegisterDTO;
import engine.user.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService{

    private ModelMapper modelMapper;
    private UserRepository userRepository;
    BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(ModelMapper modelMapper,
                           UserRepository userRepository,
                           BCryptPasswordEncoder passwordEncoder) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserQuiz registerUser(RegisterDTO request) {
        UserQuiz existingUser = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (existingUser != null) {
            throw  new ResponseStatusException(HttpStatus.BAD_REQUEST, "User with this email already exists");
        }

        UserQuiz user = modelMapper.map(request, UserQuiz.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }
}
