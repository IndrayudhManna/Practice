//package com.capgemini.training.repository;
//
//import com.capgemini.training.entity.*;
//
//
//
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
//}

package com.capgemini.training.repository;

import com.capgemini.training.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // ✅ ADD THESE

    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);

    List<Employee> findByPositionIgnoreCase(String position);
}