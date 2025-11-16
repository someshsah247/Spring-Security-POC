package com.learn.springsecurity.model.response;


import lombok.*;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthTokenResponse {
    private String token;
}
