package com.learn.springsecurity.config;

import com.learn.springsecurity.constant.UriConstants;
import com.learn.springsecurity.filter.JwtAuthFilter;
import com.learn.springsecurity.repository.EmployeeRepo;
import com.learn.springsecurity.service.EmpUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import java.util.List;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    // now we are telling spring boot , use my filter
    @Autowired
    JwtAuthFilter jwtAuthFilter;

    @Autowired
    EmployeeRepo employeeRepo;

    public UserDetailsService userDetailsService(){
        // Now we are telling to spring boot, use my UserDetailsServices ,
        // my services will go , talk to Db and give you users as you want it.
        return new EmpUserDetailsService(employeeRepo);
    }

    // This method helps to secure and non-secure some urls
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        // Create a list of RequestMatchers for all open API endpoints using PathPatternRequestMatcher
        // These endpoints are publicly accessible without authentication (permitAll)
        List<RequestMatcher> openMatchers = UriConstants.OPEN_API_ENDPOINTS.stream()
                .map(path -> PathPatternRequestMatcher.withDefaults().matcher(path))
                .collect(Collectors.toList());
        // Combine the individual open endpoint matchers into one composite matcher using OrRequestMatcher
        RequestMatcher openEndpointsMatcher = new OrRequestMatcher(openMatchers);

        // Create a list of RequestMatchers for all closed (secured) API endpoints
        // These endpoints require authentication
        List<RequestMatcher> closedMatchers = UriConstants.CLOSED_API_ENDPOINTS.stream()
                .map(path -> PathPatternRequestMatcher.withDefaults().matcher(path))
                .collect(Collectors.toList());
        // Combine the individual closed endpoint matchers into one composite matcher using OrRequestMatcher
        RequestMatcher closedEndpointsMatcher = new OrRequestMatcher(closedMatchers);

        // Configure HttpSecurity object:
        // 1. Allow all requests matching openEndpointsMatcher without authentication
        // 2. Require authentication for all requests matching closedEndpointsMatcher
        // 3. Enable HTTP Basic authentication as the authentication mechanism

        return httpSecurity
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(openEndpointsMatcher).permitAll()
                        .requestMatchers(closedEndpointsMatcher).authenticated()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .csrf(csrf -> csrf.disable())
                .build();


        //Build and return the configured SecurityFilterChain
//        return httpSecurity
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers(openEndpointsMatcher).permitAll()
//                        .requestMatchers(closedEndpointsMatcher).authenticated()
//                )
//                .httpBasic(Customizer.withDefaults()) // default login page --  now we are telling spring boot , use my filter
//                .csrf(csrf -> csrf.disable())
//                .build();

// First time use this code -- because we don't have any data in DB. We need to bypass all security code and create at least 1 user in DB.
//  return  httpSecurity
//      .authorizeHttpRequests(auth -> auth.anyRequest().permitAll()) // allow all requests
//      .httpBasic(Customizer.withDefaults())
//      .csrf(csrf -> csrf.disable()).build();

    }

    // This is bean of passwordEncoder -- it will encrypt the password.
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService());
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }

}
