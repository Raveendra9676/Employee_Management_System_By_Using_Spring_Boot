package com.employee.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice
public class EmployeeExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
//	@ResponseBody
	 public String methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException argumentNotValidException,Model model)
	{
		Map<String, String>map=new HashMap<String, String>();
	argumentNotValidException.getBindingResult().getFieldErrors().forEach((error)->
	{
		map.put(error.getField(), error.getDefaultMessage());
	});
	model.addAttribute("InvalidMsg",map);
		return "forward:/RegistrationPage";
	}
	
	@ResponseBody
	@ExceptionHandler(NoSuchElementException.class)
	public String noSuchElementExceptionHandler()
	{
		return "no data found";
	}
	

}
