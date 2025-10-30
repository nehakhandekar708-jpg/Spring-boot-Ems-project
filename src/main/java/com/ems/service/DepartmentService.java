package com.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.entity.Department;
import com.ems.repository.DepartmentRepository;

@Service
public class DepartmentService {
	
	@Autowired
	private DepartmentRepository deptRepo;

	public List<Department> getDeptList() {
		// TODO Auto-generated method stub
		return deptRepo.findAll();
	}

	public Department saveDepartmentData(Department department) {
		
		return deptRepo.save(department);
		
	}

	public Department getById(Long id) {
		// TODO Auto-generated method stub
		return deptRepo.findById(id).get();
	}

	public void getdeleteDepartment(Long id) {
		// TODO Auto-generated method stub
		
		deptRepo.deleteById(id);
		
	}

	public Object getAllDepartments() {
		// TODO Auto-generated method stub
		return deptRepo.findAll();
	}

}
