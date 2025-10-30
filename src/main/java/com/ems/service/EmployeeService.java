package com.ems.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ems.entity.Employee;
import com.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepo;
	
	//for normal list
	/*public Page<Employee> getEmployeeList(Pageable pageable){
		
		
		return employeeRepo.findAll(pageable);
		
	}
	//for search list
	/*public Page<Employee> searchEmployees(String keyword, Pageable pageable) {
		return employeeRepo.findByEmpNameContainingIgnoreCaseOrEmpDept_NameContainingIgnoreCase(keyword, keyword, pageable);
	}*/
	//for all filter
	public Page<Employee> filterEmployees(String keyword, Long departmentId,
            LocalDate startDate, LocalDate endDate,
            Double minSalary, Double maxSalary,
            Pageable pageable) {

if (keyword != null && departmentId != null && startDate != null && endDate != null && minSalary != null && maxSalary != null) {
return employeeRepo.findByEmpNameContainingIgnoreCaseAndEmpDept_IdAndJoinDateBetweenAndEmpSalaryBetween(
keyword, departmentId, startDate, endDate, minSalary, maxSalary, pageable);
}

if (keyword != null && departmentId != null) {
return employeeRepo.findByEmpNameContainingIgnoreCaseAndEmpDept_Id(keyword, departmentId, pageable);
}

if (departmentId != null) {
return employeeRepo.findByEmpDept_Id(departmentId, pageable);
}

if (keyword != null) {
return employeeRepo.findByEmpNameContainingIgnoreCaseOrEmpDept_NameContainingIgnoreCase(keyword, keyword, pageable);
}

return employeeRepo.findAll(pageable);
}



	public Employee saveEmployeeData(Employee employee) {
		
		
		return employeeRepo.save(employee);
		// TODO Auto-generated method stub
		
	}

	public Object getById(Long id) {
		
		return employeeRepo.findById(id).get();
	}
	
	
	public void getdeleteEmployee(Long id) {
		
		employeeRepo.deleteById(id);
	}
	
	  public List<Map<String, String>> getEmployeeNameAndRole() {
	        List<Object[]> results = employeeRepo.fetchEmployeeNameAndRole();
	        List<Map<String, String>> list = new ArrayList<>();
	        for (Object[] row : results) {
	            Map<String, String> map = new HashMap<>();
	            map.put("name", (String) row[0]);
	            map.put("role", (String) row[1]);
	            list.add(map);
	        }
	        return list;
	    }


	 



	 

		  
		
	}




	

	


