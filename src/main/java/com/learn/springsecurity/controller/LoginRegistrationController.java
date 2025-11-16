package com.learn.springsecurity.controller;

import com.learn.springsecurity.entity.EmployeeEntity;
import com.learn.springsecurity.model.request.AuthRequest;
import com.learn.springsecurity.model.request.EmployeeRequest;
import com.learn.springsecurity.service.EmployeeService;
import com.learn.springsecurity.service.JwtConfig;
import com.learn.springsecurity.service.LoginRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class LoginRegistrationController {

    @Autowired
    JwtConfig jwtConfig;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    LoginRegistrationService loginRegistrationService;

    @Autowired
    EmployeeService employeeService;



    @GetMapping("/testauth")
    public String testingAuthMethod(){
        // TODO: check for token
        return "This is non secured Endpoint...";
    }

    // login or auth token
    @PostMapping("/login")
    public ResponseEntity<String> getAuthToken (@RequestBody AuthRequest authRequest) {
        // send request to DB to check for correct user id and password
        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(),authRequest.getPassword()));
            if(authenticate.isAuthenticated()){
                Optional<EmployeeEntity> employee = employeeService.getEmployeeEntityByUserName(authRequest.getUsername());
                return ResponseEntity.ok(jwtConfig.generateToken(authRequest.getUsername(),employee.get().getName(),employee.get().getOfficialEmail()));
            }
        // return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        throw new UsernameNotFoundException("Username " + authRequest.getUsername() +" is not found in our System.");
    }

    // registration
    @PostMapping("/register")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<String> registerUser (@RequestBody EmployeeRequest employeeRequest) {
        // TODO : it is same as create Employee.
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("Please Create Employee");
    }

    // logout
    @GetMapping("/logout")
    public ResponseEntity<String> logout () {
        // just to get auth token
        return ResponseEntity.ok("logout");
    }


}
