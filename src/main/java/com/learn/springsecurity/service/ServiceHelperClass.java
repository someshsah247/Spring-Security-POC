package com.learn.springsecurity.service;

import com.learn.springsecurity.entity.EmployeeEntity;
import com.learn.springsecurity.model.enums.RoleEnum;
import com.learn.springsecurity.model.request.EmployeeRequest;
import com.learn.springsecurity.model.response.EmployeeResponse;
import com.learn.springsecurity.util.EmployeeValidationService;
import com.learn.springsecurity.util.UniqueStringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.learn.springsecurity.constant.IConstantKeys.STRING_NA;
import static com.learn.springsecurity.constant.IConstantKeys.STRING_SYSTEM;

@Service
public class ServiceHelperClass {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    EmployeeValidationService employeeValidationService;


    protected EmployeeEntity convertEmpRequestToEmpEntity(EmployeeRequest employeeRequest) {
        EmployeeEntity employeeEntity = new EmployeeEntity();
        // details from request object
        employeeEntity.setName(employeeRequest.getName());
        employeeEntity.setPersonalEmail(employeeRequest.getEmail());
        employeeEntity.setPassword(passwordEncoder.encode(employeeRequest.getPassword()));
        employeeEntity.setMobileNumber(employeeRequest.getMobile());
        employeeEntity.setDOB(employeeRequest.getDOB());
        // details for audit
        employeeEntity.setUsername(UniqueStringUtil.generateUniqueString(employeeRequest.getName(),employeeRequest.getMobile()));
        // TODO : need to remove
        employeeEntity.setComments("password : "+ employeeRequest.getPassword());
        employeeEntity.setOfficialEmail(employeeValidationService.formatNameToEmail(employeeRequest.getName()));
        employeeEntity.setRoles(RoleEnum.ROLE_USER.name());
        employeeEntity.setDOJ(LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        employeeEntity.setLWD(STRING_NA);
        // TODO : save username from token
        employeeEntity.setLastModified(STRING_SYSTEM);
        employeeEntity.setLastUpdatedBy(STRING_SYSTEM);
        return  employeeEntity;
    }

    public EmployeeResponse convertEmpEntityToEmpResponse(EmployeeEntity savedEmployee) {
        return EmployeeResponse.builder()
                .empId(savedEmployee.getEmpId())
                .email(savedEmployee.getOfficialEmail())
                .name(savedEmployee.getName())
                .username(savedEmployee.getUsername())
                .build();
    }

    public List<EmployeeResponse> convertEmpEntitiesToEmpResponses(Optional<List<EmployeeEntity>> optionalEmployees) {
        return optionalEmployees
                .orElse(Collections.emptyList()) // If Optional empty, use empty list
                .stream()
                .map(savedEmployee -> EmployeeResponse.builder()
                        .empId(savedEmployee.getEmpId())
                        .email(savedEmployee.getOfficialEmail())
                        .name(savedEmployee.getName())
                        .build())
                .collect(Collectors.toList());
    }
}
