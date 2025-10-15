package com.piseth.java.schooladdressservice.service.service.impl;

import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.piseth.java.schooladdressservice.domain.AdminArea;
import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;
import com.piseth.java.schooladdressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.schooladdressservice.dto.AdminAreaResponse;
import com.piseth.java.schooladdressservice.dto.AdminAreaUpdateRequest;
import com.piseth.java.schooladdressservice.exception.AdminAreaNotFounException;
import com.piseth.java.schooladdressservice.exception.ChildrenExistException;
import com.piseth.java.schooladdressservice.exception.DuplicateAreaException;
import com.piseth.java.schooladdressservice.exception.ParentNotFoundException;
import com.piseth.java.schooladdressservice.mapper.AdminAreaMapper;
import com.piseth.java.schooladdressservice.repository.AdminAreaRepository;
import com.piseth.java.schooladdressservice.service.AdminAreaService;
import com.piseth.java.schooladdressservice.validator.AdminAreaValidation;

import org.apache.commons.math3.stat.descriptive.moment.SemiVariance.Direction;
import org.springframework.data.domain.Sort;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class AdminAreaServiceImpl implements AdminAreaService {
	private final AdminAreaRepository adminAreaRepository;
	private final AdminAreaValidation validation;
	private final AdminAreaMapper mapper;
	private final Sort DEFAULT_SORTING = Sort.by(Sort.Direction.ASC, "code");

	@Override
	public Mono<AdminAreaResponse> create(AdminAreaCreateRequest response) {
		/*
		 * 1/ map from dto to entity
		 * 
		 * basic validation 2/ check parentCode exists or not 3/ ensure code is unique
		 * 4/ save 5/ map to response
		 */
		return Mono.fromCallable(() -> {
			final AdminArea candidate = mapper.toEntity(response);
			validation.validate(candidate);

			return candidate;
		}).flatMap(cadidate -> {
			return Mono.when(checkParentCode(cadidate), checkUiqueCode(cadidate)).thenReturn(cadidate)
					.flatMap(c -> adminAreaRepository.save(c).map(mapper::toDTO));

		});

	}

	// check parentCode exists or not
	private Mono<Void> checkParentCode(final AdminArea candidate) {
		if (candidate.getLevel() == AdminLevel.PROVINCE) {
			return Mono.empty();

		}
		return adminAreaRepository.existsById(candidate.getParentCode()).flatMap(xist -> {
			if (xist) {
				return Mono.empty();
			} else {
				return Mono.error(new ParentNotFoundException(candidate.getParentCode()));
			}
		});

	}

	// ensure code is unique
	private Mono<Void> checkUiqueCode(final AdminArea candidate) {
		return adminAreaRepository.existsById(candidate.getCode()).flatMap(xist -> {
			if (xist) {

				return Mono.error(new DuplicateAreaException(candidate.getCode()));
			} else {
				return Mono.empty();
			}
		});
	}

	@Override
	public Mono<AdminAreaResponse> get(String code) {
		// TODO Auto-generated method stub
		return adminAreaRepository.findById(code).switchIfEmpty(Mono.error(new AdminAreaNotFounException(code)))
				.map(mapper::toDTO);
	}

	@Override
	public Mono<Void> delete(String code) {
		// TODO Auto-generated method stub
		return adminAreaRepository.existsById(code).flatMap(exists -> {
			if (!exists) {
				return Mono.error(new AdminAreaNotFounException(code));
			}
			return adminAreaRepository.existsByParentCode(code).flatMap(hasChild -> {
				if (hasChild) {
					return Mono.error(new ChildrenExistException(code));
				}
				return adminAreaRepository.deleteById(code);
			});

		});
	}

	@Override
	public Mono<AdminAreaResponse> update(String code, AdminAreaUpdateRequest update) {
		return adminAreaRepository.findById(code).switchIfEmpty(Mono.error(new AdminAreaNotFounException(code)))
				.flatMap(entity -> {
					mapper.update(entity, update);
					return adminAreaRepository.save(entity);

				}).map(mapper::toDTO);

	}

	@Override
	public Flux<AdminAreaResponse> getList(AdminLevel level, String parentCode) {
		final boolean hasLevel = Objects.nonNull(level);
		final boolean hasParentCode = StringUtils.hasText(parentCode);
		if (hasLevel && hasParentCode) {
			return adminAreaRepository.findByLevelAndParentCode(level, parentCode, DEFAULT_SORTING).map(mapper::toDTO);

		}
		if (hasLevel) {
			return adminAreaRepository.findByLevel(level, DEFAULT_SORTING).map(mapper::toDTO);
		}
		if (hasParentCode) {
			adminAreaRepository.findByParentCode(parentCode, DEFAULT_SORTING).map(mapper::toDTO);
		}
		return adminAreaRepository.findAll(DEFAULT_SORTING).map(mapper::toDTO);
	}

}
