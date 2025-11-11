package engine.user.controller;

import engine.user.model.UserQuiz;
import engine.user.model.modelDTO.RegisterDTO;
import engine.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody @Valid RegisterDTO request) {
       UserQuiz user = userService.registerUser(request);

        return ResponseEntity.ok().location(URI.create("/api/users/" + user.getId())).build();
    }
}
