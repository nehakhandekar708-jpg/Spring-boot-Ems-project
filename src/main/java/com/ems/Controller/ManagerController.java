package com.ems.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ems.service.EmployeeService;
import com.ems.service.LeaveRequestService;



@Controller
@RequestMapping("/manager")
public class ManagerController {
	
	@Autowired
    private EmployeeService employeeService;
	
	@Autowired
    private LeaveRequestService leaveService;
	
	@GetMapping("/dashboard")
	public String viewManagerDashboard(Model model) {
		System.out.println("ooooooooooooooooooooooooooooo"+employeeService.getEmployeeNameAndRole());
		model.addAttribute("employees", employeeService.getEmployeeNameAndRole());
		 model.addAttribute("requests", leaveService.getAll());
		return "managerDashboard";
		
	}
	

}
