package com.piseth.java.schooladdressservice.mapper;

import org.mapstruct.Mapper;

import com.piseth.java.schooladdressservice.dto.UploadSummary;

@Mapper(componentModel = "spring")
public interface UploadSummaryMapper {
	UploadSummary toSummary(ImportAccumulator accumulator);

}
