package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dao.EmployeeDAO;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeDAO employeeDAO;
	
	
	public void employeeRegistration(EmployeeDetailsDTO dto)
	{
		EmployeeDetails emp=new EmployeeDetails();
		
		emp.setEmpname(dto.getEmpname());
		emp.setMobilenumber(dto.getMobilenumber());
		emp.setEmailid(dto.getEmailid());
		emp.setAddress(dto.getAddress());
		emp.setEmpsalary(dto.getEmpsalary());
		emp.setGender(dto.getGender());
		emp.setDeptno(dto.getDeptno());
		EmployeeDetails employeeDetails=employeeDAO.insertEmployeeDetails(emp);
		if(employeeDetails!=null)
		{
			
		}
		
		
	}
	
	public List<EmployeeDetails> getAllEmployeeDetails()
	{
		return employeeDAO.selectallEmployeeDetails();	
	}
	
	public boolean deleteEmployeeByUisngId(int empid)
	{
		return employeeDAO.deleteEmployeeByUisngId(empid);
	}

	public EmployeeDetails getEmployeeDetailsByUsingId(int empid) {
		
		return employeeDAO.getEmployeeDetailsByUsingId(empid);
		
	}

	public int updateEmployeeDetails(EmployeeDetails employeeDetails) {
		// TODO Auto-generated method stub
		return employeeDAO.updateEmployeeDetails(employeeDetails);
	}

	public List<EmployeeDetails> filterEmployeeDetails(String filterdata) {
		
		List<EmployeeDetails>list= employeeDAO.filterEmployeeDetails(filterdata);
		if(!list.isEmpty())
		{
			return list;
		}
		else
		{
			return null;
		}
	}

}
