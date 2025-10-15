package com.piseth.java.schooladdressservice.service.service.impl;

import java.sql.RowIdLifetime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.data.mongodb.core.aggregation.ScriptOperators.Accumulator;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;

import com.piseth.java.schooladdressservice.domain.AdminArea;
import com.piseth.java.schooladdressservice.domain.enumeration.Outcome;
import com.piseth.java.schooladdressservice.dto.AdminAreaCreateRequest;
import com.piseth.java.schooladdressservice.dto.ParseRow;
import com.piseth.java.schooladdressservice.dto.RowError;
import com.piseth.java.schooladdressservice.dto.RowResult;
import com.piseth.java.schooladdressservice.dto.UploadSummary;
import com.piseth.java.schooladdressservice.helper.RowErrorClassifier;
import com.piseth.java.schooladdressservice.mapper.AdminAreaMapper;
import com.piseth.java.schooladdressservice.mapper.ImportAccumulator;
import com.piseth.java.schooladdressservice.mapper.ParseRowMapper;
import com.piseth.java.schooladdressservice.mapper.UploadSummaryMapper;
import com.piseth.java.schooladdressservice.service.AdminAreaImportService;
import com.piseth.java.schooladdressservice.service.AdminAreaService;
import com.piseth.java.schooladdressservice.service.ExcelAdminAreaParser;
import com.piseth.java.schooladdressservice.validator.AdminAreaValidation;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AdminAreaImportServiceImpl implements AdminAreaImportService {
	private final ExcelAdminAreaParser parser;
	private final ParseRowMapper mapper;
	private final AdminAreaMapper areaMapper;
	private final AdminAreaValidation validator;
	private final AdminAreaService adminAreaService;
	private final RowErrorClassifier classifier;
	private final UploadSummaryMapper summaryMapper;

	@Override
	public Mono<UploadSummary> importExcel(FilePart file, boolean tryRun) {
		/*
		 * not recommend (side effect) AtomicInteger numOfRow = new AtomicInteger();
		 * AtomicInteger numOfInserted = new AtomicInteger(); AtomicInteger
		 * numOfDuplicate = new AtomicInteger();
		 */

	return	parser.parser(file).sort(ParseRow.BY_DEPTH).concatMap(row -> handleRow(row, tryRun))
				.reduce(new ImportAccumulator(), ImportAccumulator::accumulate)
				.map(summaryMapper::toSummary);
	

	}

	private Mono<RowResult> handleRow(final ParseRow parseRow, boolean tryRun) {
		AdminAreaCreateRequest createRequest = mapper.toCreateRequest(parseRow);
		return validate(createRequest).then(createOr(createRequest, tryRun)).map(okay -> RowResult.insert())
				.onErrorResume(ex -> {
					final Outcome outcome = classifier.classify(ex);
					final String msg = classifier.safeErrorMessage(ex);
					RowError error = new RowError(parseRow.lineNum(), parseRow.code(), msg);
					return Mono.just(RowResult.errors(outcome, error));
				});

	}

	private Mono<Boolean> createOr(final AdminAreaCreateRequest areaCreateRequest, boolean tryRun) {
		if (tryRun) {
			return Mono.just(Boolean.TRUE);
		}
		return adminAreaService.create(areaCreateRequest).thenReturn(Boolean.TRUE);

	}

	private Mono<Void> validate(AdminAreaCreateRequest areaCreateRequest) {
		return Mono.fromRunnable(() -> {
			AdminArea entity = areaMapper.toEntity(areaCreateRequest);
			validator.validate(entity);
		});
	}

	public void testReduce() {
		var list = List.of(1, 2, 3, 4);
		list.stream().reduce((a, b) -> a + b);
	}

}
