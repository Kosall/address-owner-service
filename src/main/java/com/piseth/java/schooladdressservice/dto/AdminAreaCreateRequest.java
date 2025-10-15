package com.piseth.java.schooladdressservice.dto;

import com.piseth.java.schooladdressservice.pattern.BuildPattern;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminAreaCreateRequest {
	@NotBlank
	@Pattern(regexp = BuildPattern.MY_PATTERN, message = "code must look like 12 or 120307")
	private String code;
	private String level;
	private String parentCode;
	@NotBlank
	private String khName;
	@NotBlank
	private String engName;
}
