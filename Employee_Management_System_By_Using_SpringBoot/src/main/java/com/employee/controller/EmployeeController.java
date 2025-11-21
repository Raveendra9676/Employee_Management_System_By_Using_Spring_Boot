package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import com.employee.EmployeeManagementSystemByUsingSpringBootApplication;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;
import com.employee.exception.EmployeeExceptionHandler;
import com.employee.repository.EmployeeRepository;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;

@org.springframework.stereotype.Controller
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;

	@RequestMapping("/RegistrationPage")
	public String employeeRegistrationPage(Model model) {
		model.addAttribute("employeeregistration", new EmployeeDetailsDTO());
		return "Registration";
	}

	@RequestMapping("/Registration")
	public String employeeRegistration(@Valid EmployeeDetailsDTO employeeDetailsDTO) {
		System.out.println(employeeDetailsDTO);
		employeeService.employeeRegistration(employeeDetailsDTO);

		return "redirect:/getAllEmpoyeeDetails";

	}

	@RequestMapping("/getAllEmpoyeeDetails")
	public String getAllEmpoyeeDetails(Model model) {
		List<EmployeeDetails> allemployees = employeeService.getAllEmployeeDetails();
//		System.out.println(allemployees);
		model.addAttribute("employees", allemployees);
		return "DisplayAllEmployeeDetails";

	}

	@RequestMapping("/deletebyid")
	public String deleteEmployeeByUsingId(int empid) {
		System.out.println(empid);
		employeeService.deleteEmployeeByUisngId(empid);
		return "redirect:/getAllEmpoyeeDetails";

	}

	@RequestMapping("/updateById")
	public String updateByUsingId(int empid, Model model) {
		System.out.println(empid);
		EmployeeDetails details = employeeService.getEmployeeDetailsByUsingId(empid);
		model.addAttribute("empdetails", details);
		return "UpdateEmployeeDetails";

	}

	@RequestMapping("/updateEmployeeDetails")
	public String updateEmployeeDetails(EmployeeDetails employeeDetails) {
//		System.out.println(employeeDetails);
		int num = employeeService.updateEmployeeDetails(employeeDetails);
		System.out.println("employeee details update number of rows" + num);
		return "redirect:/getAllEmpoyeeDetails";
	}

	@RequestMapping("/filterBy")
	public String filterEmployeeDetails(String filterdata ,Model model) {
		List<EmployeeDetails> filter = employeeService.filterEmployeeDetails(filterdata);
		model.addAttribute("employees", filter);
		return "DisplayAllEmployeeDetails";
		
	}

}
