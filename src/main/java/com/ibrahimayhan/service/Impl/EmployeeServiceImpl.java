package com.ibrahimayhan.service.Impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibrahimayhan.dto.DtoDepartment;
import com.ibrahimayhan.dto.DtoEmployee;
import com.ibrahimayhan.dto.DtoEmployeeIU;
import com.ibrahimayhan.exception.BaseException;
import com.ibrahimayhan.exception.ErrorMesage;
import com.ibrahimayhan.model.Department;
import com.ibrahimayhan.model.Employee;
import com.ibrahimayhan.repository.EmployeeRepository;
import com.ibrahimayhan.service.IEmployeeService;
import com.ibrahimayhan.exception.MessageType;


@Service
public class EmployeeServiceImpl implements IEmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public DtoEmployee findEmployeeById(Long id) {
		
		DtoEmployee dtoEmployee=new DtoEmployee();
		DtoDepartment dtodepartment=new DtoDepartment();

		Optional<Employee> optional= employeeRepository.findById(id);
		if(optional.isEmpty())
			throw new BaseException(new ErrorMesage(MessageType.NO_RECORD_EXIST, id.toString()));
		else {
			Employee employee=optional.get();
			
			BeanUtils.copyProperties(employee, dtoEmployee);
			BeanUtils.copyProperties(employee.getDepartment(), dtodepartment);
			dtoEmployee.setDtoDepartment(dtodepartment);
			
			return dtoEmployee;
		}
	}

	@Override
	public DtoEmployee saveEmploye(DtoEmployeeIU dtoEmployeeIU) {

		Employee employee=new Employee();
		BeanUtils.copyProperties(dtoEmployeeIU, employee);
		
		Employee dbEmployee= employeeRepository.save(employee);
		DtoEmployee dtoEmployee=new DtoEmployee();
		BeanUtils.copyProperties(dbEmployee, dtoEmployee);
		
		Department department=dbEmployee.getDepartment();
		DtoDepartment dtoDepartment=new DtoDepartment();
		BeanUtils.copyProperties(department,dtoDepartment);
		
		dtoEmployee.setDtoDepartment(dtoDepartment);
		
		return dtoEmployee;
	}

}


