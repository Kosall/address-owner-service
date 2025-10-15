package com.piseth.java.schooladdressservice.service;

import org.springframework.http.codec.multipart.FilePart;

import com.piseth.java.schooladdressservice.dto.UploadSummary;

import reactor.core.publisher.Mono;

public interface AdminAreaImportService {
	Mono<UploadSummary>importExcel(FilePart file,boolean tryRun);

}
