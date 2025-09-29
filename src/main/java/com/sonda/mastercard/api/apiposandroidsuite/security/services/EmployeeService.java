/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sonda.mastercard.api.apiposandroidsuite.security.services;

import com.sonda.mastercard.api.apiposandroidsuite.models.Employee;
import com.sonda.mastercard.api.apiposandroidsuite.repository.EmployeeRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author jorge.cisneros
 */
@Transactional
@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

//    public List<Employee> getEmployeeById(Long empId){
//        return employeeRepository.getEmployeeById(empId);
//    }
    public Employee getEmployeeById(Long empId) {
        return employeeRepository.getEmployeeById(empId);
    }

    public Employee saveEmp(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getEmployees() {
        //return employeeRepository.findAll();
        return employeeRepository.getEmployees();
    }

    @Autowired
    private EntityManager entityManager;

    public Object getEmployeeByIdTEST(Long employeeId, String depto, Long Response) {
        StoredProcedureQuery storedProcedure = entityManager.createStoredProcedureQuery("UpdEmployee");
        // Register input and output parameters
        // empId INT, IN depto VARCHAR(100), INOUT RESPONSE
        storedProcedure.registerStoredProcedureParameter("empId", Integer.class, ParameterMode.IN);
        storedProcedure.registerStoredProcedureParameter("depto", String.class, ParameterMode.IN);
        storedProcedure.registerStoredProcedureParameter("RESPONSE", Integer.class, ParameterMode.INOUT);
        storedProcedure.setParameter("empId", employeeId);
        storedProcedure.setParameter("depto", depto);
        storedProcedure.setParameter("RESPONSE", Response);
        storedProcedure.execute();
        // Get output parameters
        //String outputParam1 = (String) storedProcedure.getOutputParameterValue("response");
        Integer outputParam2 = (Integer) storedProcedure.getOutputParameterValue("RESPONSE");
        return storedProcedure.getResultList();
    }

}
