package com.ems.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ems.entity.Department;
import com.ems.entity.Employee;
import com.ems.service.DepartmentService;


@Controller
public class DepartmentController {
	@Autowired
	private DepartmentService deptService;
	//show dept list
	@GetMapping("/admin/departments")
	public String viewDepartmentList(Model model) {
		
		List<Department> list=deptService.getDeptList();
		
		model.addAttribute("department",list);
		
		return "departmentList";
		
	}
	
	//view Department add page
	@GetMapping("/addDepartment")
	public String viewAddDepartmentpage(Model model) {
		Department dept=new Department();
	    model.addAttribute("department",dept); // ✅ fixed spelling
	    return "addDepartment";
	}

	//save Dept
	@PostMapping("/savedept")
	public String saveDepartment(@Validated @ModelAttribute Department department,BindingResult result, RedirectAttributes redirectAttributes,Model model) {
		if(result.hasErrors()) {
			
			return "addDepartment";
		}
		deptService.saveDepartmentData(department);
		redirectAttributes.addFlashAttribute("message", "🗑️ Department Add successfully!");

		return  "redirect:/admin/departments";
		
	}
	//view Edit page
		@GetMapping("/editdept/{id}")
		public String viewEditDepartment(@PathVariable Long id,Model model) {
			Department department=(Department) deptService.getById(id);

			model.addAttribute("department", department);
			
			return "editDepartment";
			
		}
	//update Dept
		@PostMapping("/updatedept")
		public String updateDepartment(@Validated @ModelAttribute Department department,BindingResult result, RedirectAttributes redirectAttributes,Model model) {
			if(result.hasErrors()) {
				
				return "editDepartment";
			}
			deptService.saveDepartmentData(department);
			redirectAttributes.addFlashAttribute("message", "🗑️ Department Update successfully!");
			return  "redirect:/admin/departments";
			
		}
		
		//delete dept
		
		@GetMapping("/deletedept/{id}")
		public String deleteDepartment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
			deptService.getdeleteDepartment(id);
			redirectAttributes.addFlashAttribute("message", "🗑️ Department Delete successfully!");
			 return "redirect:/admin/departments";
			
		}
}
