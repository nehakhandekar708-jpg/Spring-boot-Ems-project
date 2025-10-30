package com.ems.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ems.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
	
	Page<Employee> findByEmpNameContainingIgnoreCaseOrEmpDept_NameContainingIgnoreCase(String name, String dept, Pageable pageable);
	Page<Employee> findByEmpDept_Id(Long deptId, Pageable pageable);
	Page<Employee> findByEmpNameContainingIgnoreCaseAndEmpDept_Id(String name, Long deptId, Pageable pageable);
	Page<Employee> findByEmpNameContainingIgnoreCaseAndEmpDept_IdAndJoinDateBetweenAndEmpSalaryBetween(
	    String name, Long deptId, LocalDate start, LocalDate end, Double min, Double max, Pageable pageable);

	//for get employee name and role
	 @Query("SELECT e.empName, e.role FROM Employee e")
	    List<Object[]> fetchEmployeeNameAndRole();
	    Employee findByempEmail(String empEmail);
	    
	    //for empdept and email
	    
	    
	   
	     
	    @Query("select e.empName,e.empEmail,d.name dept from Employee e,Department d where e.empId=d.id")
	    List<Object[]> fetchEmployeeDetails();
	    
	   


}
