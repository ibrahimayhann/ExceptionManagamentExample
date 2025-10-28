package com.ibrahimayhan.handler;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExceptionDetails<E> {
	
	private String hostName;
	
	private String Path;
	
	private Date createTime;
	
	private E message;
	
	
	
}
