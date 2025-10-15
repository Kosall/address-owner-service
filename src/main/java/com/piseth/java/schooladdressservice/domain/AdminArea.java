package com.piseth.java.schooladdressservice.domain;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.repository.Update;

import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Document("adminAreas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminArea {
	@Id
	private String code;
	
	private AdminLevel level;
	private String parentCode;
	private String khName;
	private String engName;
	private List<String>path;
	@CreatedDate
	private Instant createAt;
	@LastModifiedDate
	private Instant updateAt;
	@Version
	private Long version;
	

}
