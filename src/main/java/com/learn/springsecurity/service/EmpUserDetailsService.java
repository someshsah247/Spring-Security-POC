package com.learn.springsecurity.service;

import com.learn.springsecurity.entity.EmployeeEntity;
import com.learn.springsecurity.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmpUserDetailsService implements UserDetailsService {

   // @Autowired
    EmployeeRepo employeeRepo;

    // Constructor injection
    @Autowired
    public EmpUserDetailsService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // will get the user from DB based on Username
        Optional<EmployeeEntity> employee = employeeRepo.findByUsername(username);
        // now we need to convert EmployeeEntity object to UserDetails and return
        return employee.map(EmpUserDetails::new).orElseThrow(()-> new UsernameNotFoundException("User not found."));
    }
}
