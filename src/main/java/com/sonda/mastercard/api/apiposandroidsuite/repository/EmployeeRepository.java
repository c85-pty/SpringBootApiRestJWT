/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sonda.mastercard.api.apiposandroidsuite.repository;

import com.sonda.mastercard.api.apiposandroidsuite.models.Employee;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jorge.cisneros
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //@Query(value = "CALL GetEmployeeById(:empId);", nativeQuery = true)
    @Procedure(name = "GetEmployeeById")
    //    List<Employee> getEmployeeById(@Param("empId") Long empId);
    Employee getEmployeeById(@Param("empId") Long empId);
    
    @Procedure(name = "GetEmployees")
    List<Employee> getEmployees();
    
    @Procedure(name = "UpdEmployee", outputParameterName = "response")
    Employee getResultadoSP(@Param("empId") Long empId, @Param("depto") String depto, @Param("response") String response);
    
}
