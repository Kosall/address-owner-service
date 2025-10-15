package com.piseth.java.schooladdressservice.exception;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

public interface ClassifableError {
	Outcome getOutcome();

}
