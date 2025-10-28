package com.ibrahimayhan.service;

import com.ibrahimayhan.dto.DtoEmployee;
import com.ibrahimayhan.dto.DtoEmployeeIU;
import com.ibrahimayhan.model.Employee;

public interface IEmployeeService {
	
	public DtoEmployee findEmployeeById(Long id);

	public DtoEmployee saveEmploye(DtoEmployeeIU dtoEmployeeIU);
}
