package com.employee.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.employee.controller.EmployeeController;
import com.employee.entity.EmployeeDetails;
import com.employee.repository.EmployeeRepository;

@Repository
public class EmployeeDAO {

	@Autowired
	EmployeeRepository empr;

	public EmployeeDetails insertEmployeeDetails(EmployeeDetails employeeDetails) {
		/*
		 * insertion save(s entity) method used to save the object inside the database
		 * permenently it is a non static argumented method and retuen type method it
		 * will return entity class object
		 */

		EmployeeDetails save = empr.save(employeeDetails);
		return save;

	}

	public List<EmployeeDetails> selectallEmployeeDetails() {
		return empr.findAll();
	}

	public boolean deleteEmployeeByUisngId(int empid) {

		empr.deleteById(empid);
		return true;
	}

	public EmployeeDetails getEmployeeDetailsByUsingId(int empid) {

		return empr.findById(empid).get();

	}

	public int  updateEmployeeDetails(EmployeeDetails employeeDetails) {
		return empr.updateEmployeeNameAndEmailAndMobileNumberAndSalaryAndGenderAndAddress(employeeDetails.getEmpname(), employeeDetails.getEmailid(), employeeDetails.getEmpsalary(), employeeDetails.getMobilenumber(), employeeDetails.getDeptno(), employeeDetails.getAddress(), employeeDetails.getGender(), employeeDetails.getEmpid());
		
	}

	public List<EmployeeDetails> filterEmployeeDetails(String filterdata) {
		return empr.getByEmpnameOrAddressOrEmailidOrGender(filterdata, filterdata, filterdata, filterdata);
		
	}

}
