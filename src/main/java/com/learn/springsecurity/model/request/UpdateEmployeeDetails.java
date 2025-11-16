package com.learn.springsecurity.model.request;

import lombok.*;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEmployeeDetails {

    private String username; // based on this, will update mobile number or email
    private String mobile;
    private String email;

}
