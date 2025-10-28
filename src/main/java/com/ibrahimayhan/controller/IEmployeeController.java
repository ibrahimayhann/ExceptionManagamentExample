package com.ibrahimayhan.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ibrahimayhan.dto.DtoEmployee;
import com.ibrahimayhan.dto.DtoEmployeeIU;
import com.ibrahimayhan.model.RootEntity;

public interface IEmployeeController {

	public RootEntity<DtoEmployee> findEmployeeById(Long id);
	
	public DtoEmployee saveEmploye(DtoEmployeeIU dtoEmployeeIU);

}
