package com.ems.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
	
	
	@GetMapping("/role-redirect")
	public String redirectBasedOnRole(Authentication authentication) {
		        if (authentication.getAuthorities().stream()
		                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))) {
		            return "redirect:/admin/dashboard";
		        } else if (authentication.getAuthorities().stream()
		                .anyMatch(auth -> auth.getAuthority().equals("ROLE_MANAGER"))) {
		            return "redirect:/manager/dashboard";
		        } else if (authentication.getAuthorities().stream()
		                .anyMatch(auth -> auth.getAuthority().equals("ROLE_EMPLOYEE"))) {
		            return "redirect:/employee/dashboard";
		        } else {
		            return "redirect:/access-denied";
		        }
		    }
	
	
	
	

}
