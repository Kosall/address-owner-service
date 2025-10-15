package com.piseth.java.schooladdressservice.helper;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebExchangeBindException;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;
import com.piseth.java.schooladdressservice.exception.ClassifableError;

import jakarta.validation.ConstraintViolationException;
@Component
public class RowErrorClassifier {
	public String safeErrorMessage(final Throwable ex) {
		if(ex==null) {
			return "Unknow error!!";
		}else if(ex.getMessage()!=null) {
			return ex.getMessage();
		}
		return ex.getClass().getSimpleName();
	}
	
	
	public Outcome classify(final Throwable ex) {
		if(ex==null)return Outcome.OTHERS;
		if(ex instanceof ClassifableError classifableError) {
			return classifableError.getOutcome();
		}
		if(ex instanceof ConstraintViolationException constraintViolationException) {
			return Outcome.VALIDATION;
		}
		if(ex instanceof WebExchangeBindException bindException) {
			return Outcome.VALIDATION;
		}
		return Outcome.OTHERS;
	}

}
