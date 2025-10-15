package com.piseth.java.schooladdressservice.service.service.impl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties.Admin;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Component;

import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;
import com.piseth.java.schooladdressservice.dto.ParseRow;
import com.piseth.java.schooladdressservice.service.ExcelAdminAreaParser;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

@Component
public class ExcelAdminAreaParserImpl implements ExcelAdminAreaParser {
	private static final Set<String> REQUIRED_HEADER = Set.of("code", "level", "parentcode", "khname", "engname"

	);

	@Override
	public Flux<ParseRow> parser(FilePart file) {
		return DataBufferUtils.join(file.content()).flatMapMany(buffer -> {
			try {
				final byte[] bytes = toBytes(buffer);

				return parseByte(bytes);
			} finally {
				DataBufferUtils.release(buffer);
			}
		});

	}

	private byte[] toBytes(final DataBuffer buffer) {

		final byte[] bytes = new byte[buffer.readableByteCount()];
		buffer.read(bytes);
		return bytes;

	}

	private Flux<ParseRow> parseByte(final byte[] bytes) {

		return Mono.fromCallable(() -> readRows(bytes)).subscribeOn(Schedulers.boundedElastic())
				.flatMapMany(Flux::fromIterable);

	}

	private List<ParseRow> readRows(final byte[] bytes) throws IOException {
		final List<ParseRow> output = new ArrayList<>();
		try (Workbook wb = WorkbookFactory.create(new ByteArrayInputStream(bytes))) {
			final Sheet sheet = wb.getNumberOfSheets() > 0 ? wb.getSheetAt(0) : null;
			if (sheet == null) {
				throw new IllegalArgumentException("Excel file has no sheet");
			}
			final DataFormatter formatter = new DataFormatter(Locale.ROOT);
			final Row header = sheet.getRow(0);
			if (header == null) {
				throw new IllegalArgumentException("Missing header row");
			}
			final Map<String, Integer> index = headIndex(header, formatter);
			if (index.keySet().containsAll(REQUIRED_HEADER)) {
				throw new IllegalArgumentException("Header must contains:{code,level,parentcode,khname,engname}");
			}
			final int last = sheet.getLastRowNum();
			for (int r = 1; r <= last; r++) {
				final Row row = sheet.getRow(r);
				if (row == null)
					continue;
				final String code = getCell(row, index.get("code"), formatter);
				final String level = getCell(row, index.get("level"), formatter);
				final String parentCode = getCell(row, index.get("parentcode"), formatter);
				final String khName = getCell(row, index.get("khname"), formatter);
				final String engName = getCell(row, index.get("engname"), formatter);
				if (isBlank(code) && isBlank(level) && isBlank(parentCode) && isBlank(khName) && isBlank(engName)) {
					continue;
					}
				final AdminLevel adminLevel = parseLevel(level);
				output.add(new ParseRow(r + 1, code, adminLevel, parentCode, khName, engName));
			}
		}

		return output;
	}

	private AdminLevel parseLevel(final String raw) {
		if (raw == null) {
			return null;
		}
			
		final String u = raw.trim().toUpperCase();
		for (AdminLevel lvl : AdminLevel.values()) {
			if (lvl.name().equals(u)) {
				return lvl;
			}
		}
		throw new IllegalArgumentException("Unknown level");
	}

	private boolean isBlank(String s) {

		return s == null || s.trim().isEmpty();
	}

	private String getCell(final Row row, final Integer col, final DataFormatter formatter) {
		if (row == null || col == null) {
			return null;
		}
		final Cell cell = row.getCell(col);
		if (cell == null) {
			return null;
		}
		final String vl = formatter.formatCellValue(cell);
		if (vl == null) {
			return null;
		}
		final String lett = vl.trim();
		if (lett.isEmpty()) {
			return null;
		}
		return lett;
	}

	private Map<String, Integer> headIndex(final Row header, DataFormatter formatter) {
		final Map<String, Integer> index = new HashMap<>();
		for (int c = 0; c <= header.getLastCellNum(); c++) {
			final Cell cell = header.getCell(c);
			final String raw = cell != null ? formatter.formatCellValue(cell) : null;
			String key = raw != null ? raw.trim().toLowerCase(Locale.ROOT) : "";
			if (!key.isBlank()) {
				index.put(key, c);
			}
		}
		return index;
	}

}
