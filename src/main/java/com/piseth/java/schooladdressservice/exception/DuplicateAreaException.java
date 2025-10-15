package com.piseth.java.schooladdressservice.exception;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

import lombok.Getter;

@Getter
public class DuplicateAreaException extends AdminAreaException {

	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String coding;
	public DuplicateAreaException(final String code) {
		super(Outcome.DUPLICATE,"AdminArea already exists : "+code);
		// TODO Auto-generated constructor stub
		this.coding=code;
	}
	
	
}
