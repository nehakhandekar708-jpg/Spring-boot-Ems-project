package com.ems.entity;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

    @NotBlank(message="Name	Is Not Empty")
    private String empName;
    
    @Email(message="Email Should be Valid")
    @NotBlank(message = "Email is required")
    private String empEmail;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    @NotNull(message="Department Is Not Empty")
    private Department  empDept;
    
    @NotNull(message = "Salary is required")
    @Min(value = 1000, message = "Salary must be at least 1000")
    private Double empSalary;
    
    @NotNull(message = "Joining date is required")
    @PastOrPresent(message = "Joining date cannot be in the future")
    private LocalDate joinDate;
    
    //for take role from anthor table
    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL)
    private Empuser empUser;

    private String role;

    public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Empuser getEmpUser() {
		return empUser;
	}

	public void setEmpUser(Empuser empUser) {
		this.empUser = empUser;
	}

	// Constructors
    public Employee() {}

    public Employee(String empName, String empEmail, Department empDept, Double empSalary, LocalDate joinDate) {
        this.empName = empName;
        this.empEmail = empEmail;
        this.empDept = empDept;
        this.empSalary = empSalary;
        this.joinDate = joinDate;
    }

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empEmail=" + empEmail + ", empDept=" + empDept
				+ ", empSalary=" + empSalary + ", joinDate=" + joinDate + ", empUser=" + empUser + "]";
	}

	public String getEmpEmail() {
		return empEmail;
	}

	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}

	public Department getEmpDept() {
		return empDept;
	}

	public void setEmpDept(Department empDept) {
		this.empDept = empDept;
	}

	public Double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(Double empSalary) {
		this.empSalary = empSalary;
	}

	public LocalDate getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(LocalDate joinDate) {
		this.joinDate = joinDate;
	}

    // Getters and setters...
}
