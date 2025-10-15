package com.piseth.java.schooladdressservice.exception;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

public class ValidationException extends AdminAreaException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ValidationException(String message) {
		// TODO Auto-generated constructor stub
		super(Outcome.VALIDATION,message);
	}

}
