package com.piseth.java.schooladdressservice.dto;

import org.springframework.data.annotation.Id;

import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;
import com.piseth.java.schooladdressservice.pattern.BuildPattern;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
@Getter
public class AdminAreaUpdateRequest {
	@Id
	@Pattern(regexp = BuildPattern.MY_PATTERN,message = "code must look like 12 or 120307")
	private String code;
	@NotNull
	private AdminLevel level;
	private String parentCode;
	@NotBlank
	private String khName;
	@NotBlank
	private String engName;
}
