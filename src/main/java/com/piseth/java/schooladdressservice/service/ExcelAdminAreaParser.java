package com.piseth.java.schooladdressservice.service;

import org.springframework.http.codec.multipart.FilePart;

import com.piseth.java.schooladdressservice.dto.ParseRow;

import reactor.core.publisher.Flux;

public interface ExcelAdminAreaParser {
	Flux<ParseRow> parser(FilePart file);

}
