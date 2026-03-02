package com.collabboard.auth_service.service;

import com.collabboard.auth_service.dto.ApiResponse;
import com.collabboard.auth_service.dto.LoginRequestDTO;
import com.collabboard.auth_service.dto.LoginResponseDTO;
import com.collabboard.auth_service.dto.RegisterRequestDTO;
import com.collabboard.auth_service.entity.User;
import com.collabboard.auth_service.exception.EmailAlreadyExistsException;
import com.collabboard.auth_service.exception.InvalidCredentialsException;
import com.collabboard.auth_service.repository.UserRepository;
import com.collabboard.auth_service.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // ✅ REGISTER
    public ApiResponse register(RegisterRequestDTO request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return new ApiResponse(true, "User registered successfully");
    }

    // ✅ LOGIN
    public LoginResponseDTO login(LoginRequestDTO request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword())) {

            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getEmail());

        return new LoginResponseDTO(token);
    }
}