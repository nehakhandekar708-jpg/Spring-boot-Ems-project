package com.ems.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ems.entity.Department;
import com.ems.entity.Employee;
import com.ems.repository.DepartmentRepository;
import com.ems.service.DepartmentService;
import com.ems.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	@Autowired
	private DepartmentService deptService;
	
	@Autowired
	private DepartmentRepository deptRepo;
	//view Employee List
	@GetMapping("/admin/employees")
	public String showEmployeeList(@RequestParam(defaultValue = "0") int page,
	                               @RequestParam(required = false) String keyword,
	                               @RequestParam(required = false) Long departmentId,
	                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
	                               @RequestParam(required = false) Double minSalary,
	                               @RequestParam(required = false) Double maxSalary,
	                               Model model) {

	    Page<Employee> employeePage = employeeService.filterEmployees(
	        keyword, departmentId, startDate, endDate, minSalary, maxSalary, PageRequest.of(page, 5)
	    );

	    model.addAttribute("employeePage", employeePage);
	    model.addAttribute("departments", deptService.getAllDepartments());
	    model.addAttribute("keyword", keyword);
	    model.addAttribute("departmentId", departmentId);
	    model.addAttribute("startDate", startDate);
	    model.addAttribute("endDate", endDate);
	    model.addAttribute("minSalary", minSalary);
	    model.addAttribute("maxSalary", maxSalary);

	    return "employeeList";
	}


	
	//view addEmployee form
	
	@GetMapping("/addEmployee")
	public String viewAddEmployeepage(Model model) {
	    model.addAttribute("employee", new Employee()); // ✅ fixed spelling
	    model.addAttribute("departments", deptService.getAllDepartments());
	    return "addEmployee";
	}

	
	//save Employee
	@PostMapping("/save")
	public String saveEmployee(@Validated @ModelAttribute Employee employee, BindingResult result, RedirectAttributes redirectAttributes,Model model) {
		
		System.out.println("Validation errors: " + result.getErrorCount());

		
		 if (result.hasErrors()) {
		        return "addEmployee"; // Redisplay form with errors
		    }
		
		 Department dept = deptRepo.findById(employee.getEmpDept().getId()).orElseThrow();
		 employee.setEmpDept(dept);

		 employeeService.saveEmployeeData(employee);
		  redirectAttributes.addFlashAttribute("message", "✅ Employee saved successfully!");
		  return "redirect:/admin/employees";
	}
	
	//view Edit page
	@GetMapping("/edit/{id}")
	public String viewEditEmployee(@PathVariable Long id,Model model) {
			Employee emp=(Employee) employeeService.getById(id);
		 System.out.println("Joining Date: " + emp.getJoinDate()); // ✅ Add this
		 model.addAttribute("departments", deptService.getAllDepartments());

		model.addAttribute("employee", emp);
		
		return "editEmployee";
		
	}
	//update employee
	@PostMapping("/update")
	public String updateEmployee(@ModelAttribute Employee employee, RedirectAttributes redirectAttributes,Model model) {
		//System.out.println("Validation errors: " + result.getErrorCount());

		

	    employeeService.saveEmployeeData(employee); // same method as save
	    redirectAttributes.addFlashAttribute("message", "✅ Employee Update successfully!");
	    return "redirect:/admin/employees";
	}

	//delete Employee
	@GetMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable Long id,RedirectAttributes redirectAttributes) {
		employeeService.getdeleteEmployee(id);
		  redirectAttributes.addFlashAttribute("message", "🗑️ Employee deleted successfully!");

		 return "redirect:/admin/employees";
		
	}
}
