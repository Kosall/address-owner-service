package com.piseth.java.schooladdressservice.dto;

import java.util.Comparator;

import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;
import com.piseth.java.schooladdressservice.pattern.BuildPattern;

public record ParseRow(int lineNum, String code, AdminLevel level, String parentCode, String khName, String engName

) {
	private String trimCode() {
		if(code==null)return "";
		return code.trim();
		
	}
	
	public int depth() {
		final String kode=trimCode();
		if(kode.isEmpty() || !BuildPattern.MY_PATTERN.matches(kode)) {
			return Integer.MAX_VALUE;
		}
		return kode.length()/2;
	}
public static final Comparator<ParseRow> BY_DEPTH=Comparator.comparingInt(ParseRow::depth)
.thenComparing(ParseRow::trimCode)
.thenComparing(ParseRow::lineNum);
}
