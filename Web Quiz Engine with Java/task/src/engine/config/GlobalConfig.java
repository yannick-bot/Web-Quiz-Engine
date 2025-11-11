package engine.config;

import engine.userQuizCompletion.model.UserQuizCompletion;
import engine.userQuizCompletion.model.modelDTO.GetCompletedQuizDTO;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class GlobalConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                .authorizeHttpRequests(matcherRegistry  -> matcherRegistry
                        .requestMatchers("/api/register").permitAll()
                        .requestMatchers(HttpMethod.POST,"/actuator/shutdown").permitAll()
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .csrf(AbstractHttpConfigurer::disable)
                .build();
    }

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.typeMap(UserQuizCompletion.class, GetCompletedQuizDTO.class)
                .addMappings(m -> m.map(
                        src -> src.getQuiz().getId(),
                        GetCompletedQuizDTO::setId
                ));
        return mapper;

    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
