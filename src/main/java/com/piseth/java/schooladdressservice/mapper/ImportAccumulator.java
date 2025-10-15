package com.piseth.java.schooladdressservice.mapper;

import java.util.ArrayList;
import java.util.List;

import com.piseth.java.schooladdressservice.dto.RowError;
import com.piseth.java.schooladdressservice.dto.RowResult;

import lombok.Data;

@Data
public class ImportAccumulator {
	private int totalRow;
	private int inserted;
	private int duplicate;
	private int validationErrors;
	private int parentMissing;
	private int otherErrors;
	private List<RowError>errors=new ArrayList<>();
	
	public ImportAccumulator accumulate(final RowResult rowResult) {
		this.totalRow++;
		if(rowResult.isInserted()) {
			this.inserted++;
		}else {
			switch(rowResult.getOutcome()){
			case DUPLICATE:this.duplicate++;
			case VALIDATION:this.validationErrors++;
			case PARENT_MISSING:this.parentMissing++;
			case OTHERS:this.otherErrors++;break;
			}
			
		}
		if(rowResult.getError()!=null) {
			errors.add(rowResult.getError());
		}
		return this;
		
	}
}
