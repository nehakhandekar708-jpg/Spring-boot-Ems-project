package com.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.entity.LeaveRequest;
import com.ems.repository.LeaveRequestRepository;

@Service
public class LeaveRequestService {
	
	 @Autowired
	    private LeaveRequestRepository leaveRepo;

	public LeaveRequest saveLeave(LeaveRequest leaveRequest) {
		// TODO Auto-generated method stub
		
		return leaveRepo.save(leaveRequest);
		
	}

	public Object getAll() {
		// TODO Auto-generated method stub
		return leaveRepo.findAll();
	}

	   


}
