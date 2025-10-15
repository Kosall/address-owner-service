package com.piseth.java.schooladdressservice.validator;

import java.util.Objects;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.piseth.java.schooladdressservice.domain.AdminArea;
import com.piseth.java.schooladdressservice.domain.enumeration.AdminLevel;
import com.piseth.java.schooladdressservice.exception.ParentNotFoundException;
import com.piseth.java.schooladdressservice.exception.ValidationException;
import com.piseth.java.schooladdressservice.pattern.BuildPattern;

@Component
public class AdminAreaValidation {
	// Declares a regex pattern (like ^\d{2}(?:\d{2}){0,3}$) which enforces codes in
	// groups of two digits (12, 1203, 120305, …).
	// using a constant from BuildPattern.MY_PATTERN
	private static final Pattern PATTERN = Pattern.compile(BuildPattern.MY_PATTERN);

	// ("^\\d{2}(?:\\d{2}){0,3}$");
	// no database accessing
	public void validate(AdminArea request) {
		// validate request that is provided to ensure it is not null
		if (Objects.isNull(request)) {
			throw new ValidationException("Request is required!!");
		}
		// check level of request that is given to ensure it is not null
		if (Objects.isNull(request.getLevel())) {
			throw new ValidationException("Level of areas is required!!");
		}
		// check code in request null or blank
		if (Objects.isNull(request.getCode()) || request.getCode().isBlank()) {
			throw new ValidationException("Code is required!!");
		}
		// match pattern with request that is given

		final String coding = request.getCode().trim();
		final int depth = coding.length() / 2;

		final int expectedDepth = request.getLevel().depth();
		/*
		 * Calculates the depth by dividing code length by 2.
		 * 
		 * Example: 1201 → 4 digits → depth = 2.
		 * 
		 * Compares it to expectedDepth from request.getLevel().depth().
		 * 
		 * Example: PROVINCE.depth()=1, DISTRICT.depth()=2.
		 * 
		 * If they don’t match → throws error.
		 */
		if (depth != expectedDepth) {
			throw new ValidationException("Code depth is not matched!!" + request.getLevel());
		}
		// Rule: A province has no parent. If parentCode is set, it’s invalid.
		if (request.getLevel() == AdminLevel.PROVINCE) {
			if (request.getParentCode() != null) {
				throw new ValidationException("ParentCode must not  be null for province!");
			}
			return;
			/*
			 * For non-province levels (District, Commune, Village):
			 * 
			 * Must have a non-null parent code.
			 * 
			 * Parent code must match the regex (valid format).
			 * 
			 * Child’s code must start with parent’s code.
			 * 
			 * Example: Province 12, District must be 1203.
			 */
		} else {
			final String parentCode = request.getParentCode();
			if (Objects.isNull(parentCode) || parentCode.isBlank()) {
				throw new IllegalArgumentException("ParentCode is required for : " + request.getLevel());
			}
			if (!PATTERN.matcher(parentCode).matches()) {
				throw new ValidationException("parent-code must look like 120102");
			}
			if (!request.getCode().startsWith(parentCode)) {
				throw new ParentNotFoundException("Code must start with parent-code, do you know!? : ");
			}
		}

	}

}
