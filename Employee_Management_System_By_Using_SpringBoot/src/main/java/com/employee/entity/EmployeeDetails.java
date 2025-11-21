package com.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;


@Data
@Entity
@ToString
@Table(name = "Employee_Details")
public class EmployeeDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empid;
	@Column(nullable = false,name = "Employee_Name")
	private String empname;
	@Column(nullable = false,unique = true,name = "Employee_Email")
	private String emailid;
	@Column(nullable = false,name = "Employee_Salary")
	private double empsalary;
	@Column(nullable = false,unique = true,name = "Employee_MobileNumber")
	private long mobilenumber;
	@Column(nullable = false,name = "Employee_Deptno")
	private int deptno;
	@Column(nullable = false,name = "Employee_Address")
	private String address;
	@Column(nullable = false,name = "Employee_Gender")
	private String gender;

}
