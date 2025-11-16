package com.learn.springsecurity.controller;

import com.learn.springsecurity.model.enums.UpdateTypeEnum;
import com.learn.springsecurity.model.request.EmployeeRequest;
import com.learn.springsecurity.model.request.UpdateEmailMobileRole;
import com.learn.springsecurity.model.request.UpdateEmployeeDetails;
import com.learn.springsecurity.model.response.EmployeeResponse;
import com.learn.springsecurity.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.learn.springsecurity.constant.IConstantKeys.*;

@Slf4j
@RestController
@RequestMapping("/api/emp")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;


    @GetMapping("/testemp")
    @PreAuthorize("hasRole('USER')")
    public String testingEmpMethod(){
        return "This is secured Endpoint, only user is able to access it...";
    }

    // add emp
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<EmployeeResponse> addNewEmp(@RequestBody EmployeeRequest employeeRequest) throws Exception {
        //TODO : do validation of the request first then send to service layer
        EmployeeResponse employeeResponse = employeeService.createNewEmp(employeeRequest);
        if(employeeResponse != null)
            return ResponseEntity.ok(employeeResponse);
        else
            return ResponseEntity.internalServerError().build();
    }

    // remove emp by Id
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> removeEmp(@PathVariable String id){
        boolean isEmpDeleted = employeeService.removeEmpById(id);
        if(!isEmpDeleted)
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(INFO_MSG_DELETED_SUCCESSFULLY);
        else
            return ResponseEntity.ok().body(ERROR_MSG_DELETION_UNSUCCESSFULLY);
    }

    // edit emp
    @PutMapping("/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    // can be done by emp
    public ResponseEntity<EmployeeResponse> editEmp(@RequestBody UpdateEmployeeDetails updateEmployeeDetails){
        EmployeeResponse employeeResponse = employeeService.updateEmpInfo(updateEmployeeDetails);
        if(employeeResponse != null)
            return ResponseEntity.ok(employeeResponse);
        else
            return ResponseEntity.internalServerError().build();
    }

    // get all emp's
    @GetMapping("/allEmp")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EmployeeResponse>> getAllEmpList(){
        log.info("inside all emp method.");
        List<EmployeeResponse> employeeResponseList = employeeService.getAllEmps();
        return ResponseEntity.ok().body(employeeResponseList);
    }

    // update Role,email or mobile
    @PatchMapping("/updateRole")
    @PreAuthorize("#username == authentication.name or hasRole('ADMIN')")
    public ResponseEntity<String> updatedEmailOrMobileOrRole(@RequestBody UpdateEmailMobileRole updateRequest){
        boolean isUpdated = false;
        // TODO : validation and username is must
        if(updateRequest != null ){
            if (updateRequest.getFieldName().equalsIgnoreCase(UpdateTypeEnum.ROLE.name())){
                // TODO : additional check -- It should be admin only
                isUpdated = employeeService.updateEmployeeField(updateRequest);
            }
            else if(updateRequest.getFieldName().equalsIgnoreCase(UpdateTypeEnum.MOBILE.name()) ||
                    updateRequest.getFieldName().equalsIgnoreCase(UpdateTypeEnum.EMAIL.name()) ||
                    updateRequest.getFieldName().equalsIgnoreCase(UpdateTypeEnum.PASSWORD.name())) {
                // get emp based on username
                isUpdated = employeeService.updateEmployeeField(updateRequest);
            } else {
                ResponseEntity.badRequest().body(ERROR_MSG_FIELD_NAME_INCORRECT);
            }

        }
        return ResponseEntity.ok("");
    }

}
