package com.ibrahimayhan.dto;

import com.ibrahimayhan.model.Department;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class DtoEmployee {

	private Long id;
	
	private String name;
	
	private DtoDepartment dtoDepartment;
}
