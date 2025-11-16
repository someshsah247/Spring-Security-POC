package com.learn.springsecurity.model.response;

import lombok.*;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {

    private long empId;
    private String name;
    private String email;
    private String username;

}
