package com.ems.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ems.entity.Employee;
import com.ems.entity.Empuser;
import com.ems.repository.EmpuserRepository;

@Service
public class EmpuserService implements UserDetailsService{
	
	@Autowired
	private EmpuserRepository empuserrepo;
	
	@Autowired
	private PasswordEncoder passwordencoder;

	public Empuser saveUserData(Empuser empuser) {
		System.out.println("============hhhhhhhhhhhhhhhhhh=============");
		empuser.setPassword(passwordencoder.encode(empuser.getPassword()));
		System.out.println("============after encode=============");

		return empuserrepo.save(empuser);
		
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Empuser> empuser=empuserrepo.findByUsername(username);		
		System.out.println("========================="+new BCryptPasswordEncoder().encode("sagar123"));
		
		if(empuser.isPresent()) {
			var userobj=empuser.get();
			return User.builder().username(userobj.getUsername())
					.password(userobj.getPassword())
					.roles(userobj.getRole())
					.build();
		}else {
			
			throw new UsernameNotFoundException(username);
		}

	
	}

	/* public Optional<Empuser> validateLogin(String username, String password) {
		 	
	        Optional<Empuser> employee = empuserrepo.findByUsername(username);
	        System.out.println("in empuserrep"+password);
	        String pwd=new BCryptPasswordEncoder().encode(password);
	        System.out.println("in encrypted password"+pwd);
	        String emppwd=employee.get().getPassword();
	        System.out.println("==============="+emppwd);
	       
	            return employee;
	       
	    }*/


}
