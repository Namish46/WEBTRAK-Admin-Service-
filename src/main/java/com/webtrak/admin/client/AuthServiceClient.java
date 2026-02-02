package com.webtrak.admin.client;

import com.webtrak.admin.dto.CreateUserRequestDto;
import com.webtrak.admin.dto.UserResponseDto;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;

@Component
public class AuthServiceClient {

    private final WebClient webClient;

    public AuthServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public UserResponseDto createUser(String bearerToken, CreateUserRequestDto request) {
        try {
            return webClient.post()
                    .uri("/auth/users") // your auth service endpoint
                    .header("Authorization", bearerToken)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(UserResponseDto.class)
                    .block(); // blocking for simplicity
        } catch (WebClientResponseException e) {
            throw new RuntimeException("AuthService error: " + e.getResponseBodyAsString());
        }
    }

    public List<UserResponseDto> getAllUsers(String bearerToken) {
        try {
            return webClient.get()
                    .uri("/auth/users") // your auth service endpoint
                    .header("Authorization", bearerToken)
                    .retrieve()
                    .bodyToFlux(UserResponseDto.class)
                    .collectList()
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("AuthService error: " + e.getResponseBodyAsString());
        }
    }
}
