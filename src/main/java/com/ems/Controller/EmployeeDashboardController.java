package com.ems.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ems.entity.Department;
import com.ems.entity.Employee;
import com.ems.entity.Empuser;
import com.ems.entity.LeaveRequest;
import com.ems.repository.DepartmentRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.service.EmployeeService;
import com.ems.service.LeaveRequestService;
import com.ems.service.LeaveTypeService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/employee")
public class EmployeeDashboardController {
	
	@Autowired
	private LeaveRequestService leaveService;
	@Autowired
	private EmployeeRepository empRepo;
	
	@Autowired
	private EmployeeService empService;
	
	@Autowired
    private DepartmentRepository departmentRepository;
	
	@Autowired
	private LeaveTypeService leaveTypeService;
	
	@GetMapping("/dashboard")
	public String viewEmployeeDashboard( Model model,@ModelAttribute Employee employee) {
		List<Object[]> empDetails=empRepo.fetchEmployeeDetails();
		List<Employee> employees = new ArrayList<>();
		System.out.println("fffffffffffffff"+empDetails);
		
		  Department deptId = employee.getEmpDept(); // assuming this is a String
	        Department dept = departmentRepository.findById(deptId);

		//empDetails.forEach(d -> System.out.println(d.getEmpName() + " | " + d.getEmpEmail() + " | "));
		for (Object[] row : empDetails) {
			System.out.println("jjjj");
		    Employee emp = new Employee();
		    emp.setEmpName((String) row[0]);
		    emp.setEmpEmail((String) row[1]);
		    emp.setEmpDept(dept);
		    
		    

		   

		    employees.add(emp);
		    
		}

		System.out.println(".........................."+employees);

		model.addAttribute("employee", employees);
		model.addAttribute("leavetype", new LeaveRequest());
	    if (empDetails == null) {
	        return "redirect:/custom-login"; // fallback if session expired
	    }

	    return "employeeDashboard";
	}

	  



}
