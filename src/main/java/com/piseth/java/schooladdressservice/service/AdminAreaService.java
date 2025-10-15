package com.piseth.java.schooladdressservice.service;

import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;
import com.piseth.java.schooladdressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.schooladdressservice.dto.AdminAreaResponse;
import com.piseth.java.schooladdressservice.dto.AdminAreaUpdateRequest;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AdminAreaService {
	Mono<AdminAreaResponse>create(AdminAreaCreateRequest dto);
	Mono<AdminAreaResponse>get(String code);
	Mono<Void>delete(String code);
	Mono<AdminAreaResponse>update(String code,AdminAreaUpdateRequest update);
	Flux<AdminAreaResponse>getList(AdminLevel level,String parentCode);

}
