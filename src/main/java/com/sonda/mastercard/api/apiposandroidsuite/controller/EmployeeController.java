/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sonda.mastercard.api.apiposandroidsuite.controller;

import com.sonda.mastercard.api.apiposandroidsuite.models.Employee;
import com.sonda.mastercard.api.apiposandroidsuite.payload.request.EmployeeRequest;
import com.sonda.mastercard.api.apiposandroidsuite.payload.response.EmployeeResponse;
import com.sonda.mastercard.api.apiposandroidsuite.payload.response.JwtResponse;
import com.sonda.mastercard.api.apiposandroidsuite.payload.response.MessageResponse;
import com.sonda.mastercard.api.apiposandroidsuite.payload.response.ResponseHandler;
import com.sonda.mastercard.api.apiposandroidsuite.security.services.EmployeeService;
import jakarta.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jorge.cisneros
 */
@RestController
@RequestMapping("/api/v1/master")
public class EmployeeController {

    // creating a logger
    Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/log")
    public String log() {
        // Logging various log level messages
        logger.trace("Log level: TRACE");
        logger.info("Log level: INFO");
        logger.debug("Log level: DEBUG");
        logger.error("Log level: ERROR");
        logger.warn("Log level: WARN");

        return "Hey! You can check the output in the logs";
    }

    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    @GetMapping("/employees/{id}")
    /*public List<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }*/
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    @GetMapping("/employeesBy/{id}")
    public ResponseEntity<Object> getEmployeeByApiId(@PathVariable Long id) {
        Employee data = employeeService.getEmployeeById(id);
        //return ResponseHandler.generateResponse("Successfully retrieved data!", HttpStatus.OK, data);
        return ResponseHandler.generateResponse(new MessageResponse("Successfully retrieved data!", "00"), HttpStatus.OK, data);
    }

    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    @PostMapping("/empsp")
    //@PostMapping(name = "/empSP", produces = "application/json", consumes = "application/json")
    public ResponseEntity<Object> getTest(@Valid @RequestBody EmployeeRequest employee) {
        Object data = null;
        Long response = -1L;
        try {
            
            data = employeeService.getEmployeeByIdTEST(employee.getId(), employee.getDepartment(), response);
            
        } catch (Exception ex) {
            logger.error("Log level: ERROR, "+ex.getMessage());
        }

        return ResponseHandler.generateResponse(new MessageResponse("Successfully retrieved data!", "00"), HttpStatus.OK, data);
    }

    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employeeService.getEmployees();
    }

    /*@GetMapping("/employees/{id}")
    public Object getEmployeeById(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }*/
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    @PostMapping("/saveEmp")
    public Employee save(@RequestBody Employee employee) {
        return employeeService.saveEmp(employee);
    }

    // @Valid @RequestBody LoginRequest loginRequest
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    @PostMapping("/saveEmpTest")
    public Employee saveTest(@RequestBody Employee employee) {
        return employeeService.saveEmp(employee);
    }

}
