package com.learn.springsecurity.model.request;

import jakarta.persistence.Column;
import lombok.*;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequest {

    private String name;
    private String email;
    private String password;
    private String DOB;
    private String mobile;
}
