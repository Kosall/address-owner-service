package com.piseth.java.schooladdressservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.piseth.java.schooladdressservice.dto.UploadSummary;
import com.piseth.java.schooladdressservice.service.AdminAreaImportService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin-area")
public class AdminAreaUploadController {
	private final AdminAreaImportService importService;
	@PostMapping(value = "/upload-excel",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@ResponseStatus(HttpStatus.OK)
	public Mono<UploadSummary> uploading(@RequestPart("file") final FilePart file,@RequestParam(defaultValue = "false") final boolean tryRun){
		
		return importService.importExcel(file, tryRun);
	}

}
