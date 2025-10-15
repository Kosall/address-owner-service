package com.piseth.java.schooladdressservice.exception;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

public class ChildrenExistException extends AdminAreaException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ChildrenExistException(String code) {
		super(Outcome.VALIDATION,"cannot delete this, because it has a lot of children!!");
		// TODO Auto-generated constructor stub
	}

}
