package com.piseth.java.schooladdressservice.dto;

import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;

import lombok.AllArgsConstructor;
import lombok.Getter;
@AllArgsConstructor
@Getter
public final class RowResult {
	private final Outcome outcome;
	private final RowError error;
	
	
	public static RowResult insert() {
		return new RowResult(Outcome.INSERTED, null);
	}
	public static RowResult errors( final Outcome outcome, final RowError error) {
		return new RowResult(outcome, error);
	}
	public boolean isInserted() {
		return this.outcome==Outcome.INSERTED;
	}

}
