package com.learn.springsecurity.model.request;

import lombok.*;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEmailMobileRole {

    private String username;
    private String fieldName; // Mobile or Email or Role
    private String fieldValue; // its value

}
