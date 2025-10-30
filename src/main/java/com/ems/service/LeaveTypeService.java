package com.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.entity.LeaveType;
import com.ems.repository.LeaveTypeRepository;

@Service
public class LeaveTypeService {
	
	@Autowired
	private LeaveTypeRepository leaveTypeRepo;
	
	public List<LeaveType> getAllType(){
		return leaveTypeRepo.findAll();
		
	}

}
