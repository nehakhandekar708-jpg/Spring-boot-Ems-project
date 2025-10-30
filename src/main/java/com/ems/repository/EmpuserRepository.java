package com.ems.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Empuser;

@Repository
public interface EmpuserRepository extends JpaRepository<Empuser, Long> {

	

	Optional<Empuser> findByUsername(String username);

}
