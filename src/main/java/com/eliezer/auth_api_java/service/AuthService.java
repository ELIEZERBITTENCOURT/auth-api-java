package com.eliezer.auth_api_java.service;

import com.eliezer.auth_api_java.dto.AuthResponse;
import com.eliezer.auth_api_java.dto.LoginDTO;
import com.eliezer.auth_api_java.entity.Role;
import com.eliezer.auth_api_java.entity.User;
import com.eliezer.auth_api_java.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse login(LoginDTO dto){

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())){
            throw new RuntimeException("Senha inválida");
        }

        String accessToken = jwtService.generateToken(
                user.getEmail(),
                user.getRole().name(),
                user.getName()
        );

        String refreshToken = jwtService.generateRefreshToken(user.getEmail());

        return new AuthResponse(accessToken, refreshToken);
    }

    public User findByEmail(String email){
    return userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }


    @Transactional
    public User register(User user){

        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            throw new RuntimeException("Email já cadastrado");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if(user.getRole() == null){
            user.setRole(Role.USER);
        }

        return userRepository.save(user);
    }
}
