package com.ibrahimayhan.controller.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibrahimayhan.controller.IEmployeeController;
import com.ibrahimayhan.controller.RestBaseController;
import com.ibrahimayhan.dto.DtoEmployee;
import com.ibrahimayhan.dto.DtoEmployeeIU;
import com.ibrahimayhan.model.RootEntity;
import com.ibrahimayhan.service.IEmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/employee")
public class EmployeeControllerImpl extends RestBaseController implements IEmployeeController{

	@Autowired
	private IEmployeeService employeeService;
	
	@GetMapping("/list/{id}")
	@Override
	public RootEntity<DtoEmployee> findEmployeeById(@PathVariable(value = "id") Long id) {
		//return employeeService.findEmployeeById(id);
		return ok(employeeService.findEmployeeById(id));
		//error yazdık ama kullanmıyoruz kullanmak için burada try catche almak gerekir ama biz zaten exceptionları handler ile yakaladığımız iççin burada error kullanmıyoruz
	}
	
	@PostMapping("/save")
	@Override
	public DtoEmployee saveEmploye(@RequestBody @Valid DtoEmployeeIU dtoEmployeeIU) {

		return employeeService.saveEmploye(dtoEmployeeIU);
		
	}

}
