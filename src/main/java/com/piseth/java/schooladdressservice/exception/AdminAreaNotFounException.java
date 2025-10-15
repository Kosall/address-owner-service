package com.piseth.java.schooladdressservice.exception;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

public class AdminAreaNotFounException extends AdminAreaException {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6770351500499674103L;

	public AdminAreaNotFounException(String coding) {
		super(Outcome.OTHERS,"AdminArea not found :"+coding);
		// TODO Auto-generated constructor stub
	}

}
