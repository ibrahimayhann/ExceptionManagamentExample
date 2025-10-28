package com.ibrahimayhan.handler;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.ibrahimayhan.handler.ApiError;
import com.ibrahimayhan.exception.BaseException;

@ControllerAdvice //Bu anotasyon exceptionları yakalayabilmek için gerekli 
public class GlobalExceptionHandler {

	@ExceptionHandler(value = {BaseException.class})//metodun exceptionları yakalayabilmesi için gerekli
	public ResponseEntity<ApiError> handleBaseException(BaseException exception ,WebRequest request) {
		
		return ResponseEntity.badRequest().body(createApiError(exception.getMessage(), request));
	}
	
	
	public <E> ApiError<E> createApiError(E message, WebRequest request){
			
			ApiError<E> apiError=new ApiError<>();
			apiError.setStatus(HttpStatus.BAD_REQUEST.value());
			
			ExceptionDetails<E> exception=new ExceptionDetails<>();
			
			exception.setCreateTime(new Date());
			exception.setHostName(getHostName());
			exception.setPath(request.getDescription(false).substring(4));
			exception.setMessage(message);
			
			apiError.setException(exception);
			
			return apiError;
		}
	
	
	private String getHostName() {
		
		try {
			return InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	
	// validation hatalarını handler ettiğimiz yer
	
	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handlehandleMethodArgumentNotValidException(MethodArgumentNotValidException ex,WebRequest request){
		
		Map<String, List<String>> errorsMap=new HashMap<>();
		
		for (ObjectError objectError : ex.getBindingResult().getAllErrors()) {
			
			if(objectError instanceof FieldError fieldError) {
				
				String fieldName=fieldError.getField();
				String errorMessage=fieldError.getDefaultMessage();
				
				errorsMap.computeIfAbsent(fieldName, k->new ArrayList<>()).add(errorMessage);
				
			}else {
				String errorMessage=objectError.getDefaultMessage();
				errorsMap.computeIfAbsent("Global",k->new ArrayList<>()).add(errorMessage);
			}
			
		}
		
		
        return ResponseEntity.badRequest().body(createApiError(errorsMap, request));

	}
	
	
	
	
	
	
	
	
}
