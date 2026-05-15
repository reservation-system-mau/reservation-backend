package com.example.reservation_system.service;

import com.example.reservation_system.dto.request.LoginRequest;
import com.example.reservation_system.dto.request.RegisterRequest;
import com.example.reservation_system.dto.response.AuthResponse;
import com.example.reservation_system.entity.User;
import com.example.reservation_system.enums.Role;
import com.example.reservation_system.repository.UserRepository;
import com.example.reservation_system.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    // Kayıt ol
    public AuthResponse register(RegisterRequest request) {

        // Email daha önce kullanılmış mı?
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Bu email zaten kullanılıyor!");
        }

        // Yeni kullanıcı oluştur
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);

        // Token üret ve döndür
        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getEmail(), user.getRole().name());
    }

    // Giriş yap
    public AuthResponse login(LoginRequest request) {

        // Email ve şifreyi doğrula
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Kullanıcıyı bul
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        // Token üret ve döndür
        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getEmail(), user.getRole().name());
    }
}