package com.ems.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ems.entity.Employee;
import com.ems.entity.LeaveRequest;
import com.ems.entity.LeaveType;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRequestRepository;
import com.ems.repository.LeaveTypeRepository;
import com.ems.service.EmployeeService;
import com.ems.service.LeaveRequestService;
import com.ems.service.LeaveTypeService;

@Controller
public class LeaveController {
	
	@Autowired
    private LeaveRequestService leaveService;
    @Autowired
    private LeaveTypeRepository leaveTypeRepo;

    @Autowired
    private LeaveTypeService leaveTypeService;
    
    @Autowired
    private LeaveRequestRepository leaveRequestRepo;
    
    @Autowired
    private EmployeeService empservice;
    
    @Autowired
    private EmployeeRepository empRepo;
    
    @GetMapping("/request")
    public String showForm(Model model,Long id) {
        model.addAttribute("leaveRequest", new LeaveRequest());
		   model.addAttribute("leavetypes", leaveTypeService.getAllType());
		   model.addAttribute("employee", empRepo.findAll());
        return "leaveForm";
    }
    
      //save leave request
    @PostMapping("/saveLeave")
    public String saveLeaveRequest(@ModelAttribute LeaveRequest leaveRequest,Model model) {
    	
    	leaveService.saveLeave(leaveRequest);
    	model.addAttribute("message", "Leave request submitted successfully!");
		return "leaveForm";
    	
    }
 
    //approve leave status
    @PostMapping("/approve/{id}")
    public String approveLeave(@PathVariable Long id) {
        LeaveRequest request = leaveRequestRepo.findById(id).orElse(null);
        if (request != null) {
            request.setStatus("APPROVED");
            leaveRequestRepo.save(request);
        }
        return "leaveList";
    }
    
    //reject
    @PostMapping("/reject/{id}")
    public String rejectLeave(@PathVariable Long id) {
        LeaveRequest request = leaveRequestRepo.findById(id).orElse(null);
        if (request != null) {
            request.setStatus("REJECTED");
            leaveRequestRepo.save(request);
        }
        return "leaveList";
    }



    

	
	


}
