package com.ems.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ems.entity.Employee;
import com.ems.entity.Empuser;
import com.ems.service.EmployeeService;
import com.ems.service.EmpuserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


@Controller
public class HomeController {
	
	@Autowired
	private EmpuserService empuserservice;
	
	@Autowired
	private EmployeeService empService;
	
	@GetMapping("/home")
	public String handleHome() {
		return "home";
		
	}
	// open register page
	@GetMapping("/register")
	public String showRegisterPage(Model model) {
		

		model.addAttribute("empuser",new Empuser());
		System.out.println("============inside view=============");
		return "register";
		}
	
	//save user
	
	@PostMapping("/register/saveuser")
	public String saveUser(@ModelAttribute Empuser empuser) {
		System.out.println("============inside saveuser=============");

		empuserservice.saveUserData(empuser);
		
		return "redirect:/login";
	}
	
	
	@GetMapping("/login")
	public String showLoginPage() {
		System.out.println("llllllllllllllllllllllogin");

	    return "login"; // returns login.html
	}

	// open register page
/*	@PostMapping("/custom-login")
	public String login(@RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {
		System.out.println("in post");

		Optional<Empuser> emp = empuserservice.validateLogin(username, password);
		System.out.println("in data post"+emp);
		if (emp.isPresent()) {
			System.out.println("in side if post");

			session.setAttribute("loggedInEmployee", emp.get());
			return "redirect:/role-redirect";
		} else {
			model.addAttribute("error", "Invalid credentials");
			return "login";
		}

		}*/
	

}
