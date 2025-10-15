package com.piseth.java.schooladdressservice.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.piseth.java.schooladdressservice.domain.AdminArea;
import com.piseth.java.schooladdressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.schooladdressservice.dto.AdminAreaResponse;
import com.piseth.java.schooladdressservice.dto.AdminAreaUpdateRequest;

@Mapper(componentModel = "spring",
unmappedTargetPolicy = ReportingPolicy.IGNORE,
nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AdminAreaMapper {
	@Mapping(target = "path",expression = "java(buildPath(dto.getCode()))")
	
	
	AdminArea toEntity(AdminAreaCreateRequest dto);
	default  List<String> buildPath(String code){
		if(Objects.isNull(code)|| code.isBlank()) {
			return List.of();
		}
		final String trim = code.trim();
		
		final int ln=trim.length();
		if(ln%2!=0 || ln>8) {
			return List.of(trim);
		}
		
		List<String> path=new ArrayList<>(ln/2);
		
		for(int i=2;i<=ln;i+=2) {
			path.add(trim.substring(0,i));
		}
		
	
		return path;
	}
	
	
	void update(@MappingTarget AdminArea target,AdminAreaUpdateRequest dto);
	AdminAreaResponse toDTO(AdminArea entity);
	

}
