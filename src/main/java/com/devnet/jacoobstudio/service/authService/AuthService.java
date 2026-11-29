package com.devnet.jacoobstudio.service.authService;

import com.devnet.jacoobstudio.model.User;
import com.devnet.jacoobstudio.request.RegisterRequest;
import com.devnet.jacoobstudio.response.AuthResponse;

public interface AuthService {
        public AuthResponse register(RegisterRequest registerRequest);
}
