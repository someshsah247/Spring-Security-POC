package com.learn.springsecurity.service;

import com.learn.springsecurity.entity.EmployeeEntity;
import com.learn.springsecurity.model.request.EmployeeRequest;
import com.learn.springsecurity.model.request.UpdateEmailMobileRole;
import com.learn.springsecurity.model.request.UpdateEmployeeDetails;
import com.learn.springsecurity.model.response.EmployeeResponse;
import com.learn.springsecurity.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    ServiceHelperClass serviceHelperClass;

    @Autowired
    EmployeeRepo employeeRepo;


    public EmployeeResponse createNewEmp(EmployeeRequest employeeRequest) throws Exception {
        // convert EmployeeRequest To EmployeeEntity object and // Save Emp to DB
        EmployeeEntity savedEmployee = employeeRepo.save(serviceHelperClass.convertEmpRequestToEmpEntity(employeeRequest));
        if (savedEmployee.getEmpId() != null){
            // convert EmployeeEntity to EmployeeResponse object
            return serviceHelperClass.convertEmpEntityToEmpResponse(savedEmployee);
        } else {
            throw new Exception("Employee Entity is not saved.");
        }
    }

    public List<EmployeeResponse> getAllEmps() {
       Optional<List<EmployeeEntity>> listOfEmps = Optional.of(employeeRepo.findAll());
        // convert listOf Emp Entity to Emp Response
        return serviceHelperClass.convertEmpEntitiesToEmpResponses(listOfEmps);
    }

    public boolean removeEmpById(String id) {
        // delete emp by id
        employeeRepo.deleteById(Long.parseLong(id));
        // now try to fetch same emp
        Optional<EmployeeEntity> emp = employeeRepo.findById(Long.parseLong(id));
        // if , emp with id present it means it's not deleted.
        return emp.isPresent();
    }

    // This method is called by emp
    public EmployeeResponse updateEmpInfo(UpdateEmployeeDetails updateEmployeeDetails) {
        // get existing Emp from DB by username 
        Optional<EmployeeEntity> existingEmp = getEmployeeEntityByUserName(updateEmployeeDetails.getUsername());
        EmployeeEntity employeeEntity = null ;
        if(existingEmp.isPresent()){
            employeeEntity = EmployeeEntity.builder()
                    .username(existingEmp.get().getUsername())
                    .mobileNumber(updateEmployeeDetails.getMobile())
                    .personalEmail(updateEmployeeDetails.getEmail())
                    .build();
            return serviceHelperClass.convertEmpEntityToEmpResponse(employeeRepo.save(employeeEntity));
        }
        // if emp not found
        return  new EmployeeResponse(); // send empty emp response.
    }

    // this method is called by -- MANAGER , HR, ADMIN
    /**
     * Dynamically updates a single field of EmployeeEntity by username.
     * @param request UpdateEmailMobileRole object containing username, fieldName, fieldValue
     * @return true if the update succeeded, false otherwise
     */
    public boolean updateEmployeeField(UpdateEmailMobileRole request) {
        // Find employee by username
        Optional<EmployeeEntity> optionalEmployeeEntity = employeeRepo.findByUsername(request.getUsername());
        EmployeeEntity employee = null;
        if (optionalEmployeeEntity.isEmpty()) {
            return false; // employee not found
        }

        // employee found
        employee = optionalEmployeeEntity.get();

        try {
            // Get the field by name, set it accessible, and set the new value
            Field field = EmployeeEntity.class.getDeclaredField(request.getFieldName());
            field.setAccessible(true);
            field.set(employee, request.getFieldValue());
        } catch (NoSuchFieldException | IllegalAccessException e) {
            // Field does not exist or cannot be accessed
            return false;
        }

        // Persist the updated entity
        employeeRepo.save(employee);
        return true;
    }


    public Optional<EmployeeEntity> getEmployeeEntityByUserName(String username) {
        return employeeRepo.findByUsername(username);
    }
    
}
