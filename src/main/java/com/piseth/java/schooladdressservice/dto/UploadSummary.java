package com.piseth.java.schooladdressservice.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UploadSummary {
	private int totalRow;
	private int inserted;
	private int duplicate;
	private int validationErrors;
	private int parentMissing;
	private int otherErrors;
	private List<RowError>errors;
	

}
