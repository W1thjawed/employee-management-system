package com.champion.EmsApplication.config;

import com.champion.EmsApplication.entity.User;
import com.champion.EmsApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class InitialOwnerConfig {

    @Bean
    CommandLineRunner createInitialOwner(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.initial-owner.username:}") String username,
            @Value("${app.initial-owner.password:}") String password
    ) {

        return args -> {

            boolean ownerExists = userRepository.findAll()
                    .stream()
                    .anyMatch(user -> "OWNER".equals(user.getRole()));

            if (ownerExists) {
                return;
            }

            if (username.isBlank() || password.isBlank()) {
                return;
            }

            User owner = User.builder()
                    .username(username)
                    .password(passwordEncoder.encode(password))
                    .role("OWNER")
                    .build();

            userRepository.save(owner);

            System.out.println("Initial OWNER account created.");
        };
    }
}