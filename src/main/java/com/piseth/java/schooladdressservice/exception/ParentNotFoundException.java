package com.piseth.java.schooladdressservice.exception;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

public class ParentNotFoundException  extends AdminAreaException{

	public ParentNotFoundException(final String parentCode) {
		super(Outcome.PARENT_MISSING,"Parent of code not found :"+parentCode);
		// TODO Auto-generated constructor stub
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

}
