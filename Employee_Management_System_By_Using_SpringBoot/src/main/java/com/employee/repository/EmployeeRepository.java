package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.employee.entity.EmployeeDetails;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<EmployeeDetails, Integer>{
	
	
	@Modifying
	@Transactional
	@Query("update EmployeeDetails emp set emp.empname=?1,emp.emailid=?2, emp.empsalary=?3,emp.mobilenumber=?4,emp.deptno=?5,emp.address=?6,emp.gender=?7 where emp.empid=?8")
	int updateEmployeeNameAndEmailAndMobileNumberAndSalaryAndGenderAndAddress(String name,String email,double salary,long mobile,int deptno,String address,String gender,int empid);

	List<EmployeeDetails> getByEmpnameOrAddressOrEmailidOrGender(String empname, String address, String emailid, String gender);

	
	

}

