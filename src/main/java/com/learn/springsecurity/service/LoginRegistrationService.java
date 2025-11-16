package com.learn.springsecurity.service;

import com.learn.springsecurity.entity.EmployeeEntity;
import com.learn.springsecurity.model.request.AuthRequest;
import com.learn.springsecurity.repository.EmployeeRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LoginRegistrationService {

    @Autowired
    ServiceHelperClass serviceHelperClass;

    @Autowired
    EmployeeRepo employeeRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    public boolean varifyCredentials(AuthRequest authRequest) {
        EmployeeEntity employee = employeeRepo.findByUsername(authRequest.getUsername()).orElse(null);
        if(employee != null){
            log.debug("varifyCredentials -- employee username {}.", employee.getUsername());
            return  employee.getPassword().equals(passwordEncoder.encode(authRequest.getPassword()));
        }
        log.debug("varifyCredentials -- employee {} not found.", authRequest.getUsername());
        return false;
    }
}
