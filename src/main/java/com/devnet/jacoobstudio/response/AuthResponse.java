package com.devnet.jacoobstudio.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public class AuthResponse {
    @JsonProperty
    private String accessToken;
    @JsonProperty
    private String refreshToken;
}
