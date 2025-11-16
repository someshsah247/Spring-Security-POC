package com.learn.springsecurity.model.request;

import lombok.*;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {

    private String username;
    private String password;

}
