package com.devnet.jacoobstudio.service.authService;

import com.devnet.jacoobstudio.model.Roles;
import com.devnet.jacoobstudio.model.User;
import com.devnet.jacoobstudio.repository.UserRepository;
import com.devnet.jacoobstudio.request.RegisterRequest;
import com.devnet.jacoobstudio.response.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    @Override
    public AuthResponse register( RegisterRequest registerRequest) {
        User user = User.builder()
                .fullname(registerRequest.getFullname())
                .email(registerRequest.getEmail())
                .age(registerRequest.getAge())
                .phone_number(registerRequest.getPhone_number())
                .password(registerRequest.getPassword())
                .role(Roles.USER)
                .build();
        userRepository.save(user);

        var jwtToken = jwtService.generateToken(user);
        var jwtRefreshToken=jwtService.generateRefreshToken(new HashMap<>(),user);

        return AuthResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(jwtRefreshToken)
                .build();
    }
}
