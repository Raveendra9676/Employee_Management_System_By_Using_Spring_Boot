package com.employee.dto;

import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDetailsDTO {
	
	@NotNull(message = "Employee name shoud not be null")
	@NotBlank(message = " Employee Name not contains blank at String ")
	
	@Pattern(regexp = "^[A-Za-z]+$",message = "Name shoud not contains digits")
	private String empname;
	@Email(message = "Invalid Email")
	@NotNull(message = "Employee Email shoud not be null")
	@NotBlank(message = " Employee Email not contains any blank ")
	private String emailid;
	@NotNull(message = "Employee Salary shoud not be null")
	@PositiveOrZero(message = "Salary Shoud Be Zero Or More Than Zero")
	private double empsalary;
	@NotNull(message = "Employee Mobile number shoud not be null")
	@Max(value = 9999999999l ,message = "Invalid Mobile number")
	@Min(value = 6000000000l,message = "Mobile number Shoud starts with 6 or 7 or 8 or 9")
	private long mobilenumber;
	@PositiveOrZero(message = "deptno Shoud Be Zero Or More Than Zero")
	private int deptno;
	@NotNull(message = "Employee Address shoud not be null")
	private String address;
	@NotNull(message = "Employee Gender shoud not be null")
	private String gender;

}
