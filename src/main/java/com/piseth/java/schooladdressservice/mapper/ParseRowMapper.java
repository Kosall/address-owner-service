package com.piseth.java.schooladdressservice.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import com.piseth.java.schooladdressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.schooladdressservice.dto.ParseRow;

@Mapper(componentModel = "spring")

public interface ParseRowMapper {
	AdminAreaCreateRequest toCreateRequest(ParseRow row);

}
