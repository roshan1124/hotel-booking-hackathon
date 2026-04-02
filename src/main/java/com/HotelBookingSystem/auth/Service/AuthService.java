package com.HotelBookingSystem.auth.Service;

import com.HotelBookingSystem.auth.Entity.UserEntity;
import com.HotelBookingSystem.auth.Repository.UserRepository;
import com.HotelBookingSystem.auth.dto.RegisterRequest;
import com.HotelBookingSystem.auth.dto.LoginRequest;
import com.HotelBookingSystem.auth.dto.AuthResponse;
import com.HotelBookingSystem.auth.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import java.util.Optional;

@Service
public class AuthService implements UserDetailsService {

    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities("ROLE_USER")
                .build();
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return new AuthResponse(0, null, null, "Email already registered!", null);
        }

        UserEntity user = new UserEntity(
                request.getEmail(),
                request.getPassword(),
                request.getFullName()
        );

        userRepository.save(user);

        return new AuthResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                "Registration successful!",
                null
        );
    }

    public AuthResponse login(LoginRequest request) {
        Optional<UserEntity> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty()) {
            return new AuthResponse(0, null, null, "User not found!", null);
        }

        UserEntity user = userOptional.get();

        if (!user.getPassword().equals(request.getPassword())) {
            return new AuthResponse(0, null, null, "Invalid password!", null);
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                "Login successful!",
                token
        );
    }
}