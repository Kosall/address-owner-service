package com.piseth.java.schooladdressservice.exception;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

public class AdminAreaException extends RuntimeException implements ClassifableError{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final Outcome outcome;
	
	public AdminAreaException(final Outcome outcome, String message) {
		super(message);
		this.outcome=outcome;
		
	}
	public AdminAreaException(final Outcome outcome,final String message,final Throwable cause) {
		super(message,cause);
		this.outcome=outcome;
	}
	@Override
	public Outcome getOutcome() {
		// TODO Auto-generated method stub
		return this.outcome;
	}

}
