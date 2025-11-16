package com.learn.springsecurity.service;

import com.learn.springsecurity.entity.EmployeeEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


public class EmpUserDetails implements UserDetails {

    //define variables
    private final String username;
    private final String password;
    private final String roleList;

    //write constructor
    public EmpUserDetails(EmployeeEntity employeeEntity){
        username = employeeEntity.getUsername();
        password = employeeEntity.getPassword();
        roleList = employeeEntity.getRoles();

    }

    // method to convert role string into list of roles
    private List<GrantedAuthority> convertRolesToAuthorities(String roleString) {
        if (roleString == null || roleString.isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.stream(roleString.split(","))
                .map(String::trim)
                .filter(role -> !role.isEmpty())
                .map(SimpleGrantedAuthority::new) // convert each role to GrantedAuthority
                .collect(Collectors.toList());
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return convertRolesToAuthorities(roleList);
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }
}
