package com.piseth.java.schooladdressservice.dto;

import java.time.Instant;
import java.util.List;

import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminAreaResponse {
	private String code;

	private AdminLevel level;
	private String parentCode;
	private String khName;
	private String engName;
	private List<String> path;
	private Instant createAt;
	private Instant updateAt;
}
