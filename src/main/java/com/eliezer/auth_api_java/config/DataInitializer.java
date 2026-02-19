package com.eliezer.auth_api_java.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.eliezer.auth_api_java.entity.Role;
import com.eliezer.auth_api_java.entity.User;
import com.eliezer.auth_api_java.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args){

        if(userRepository.findByEmail("admin@email.com").isEmpty()){

            User admin = User.builder()
                    .name("ADMIN MASTER")
                    .email("admin@email.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build();

            userRepository.save(admin);
        }
    }
}

