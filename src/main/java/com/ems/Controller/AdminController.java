package com.ems.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

	 @GetMapping("/dashboard")
	    public String showAdminDashboard() {
	        return "admin_dashboard"; // maps to templates/admin/dashboard.html
	    }

}
