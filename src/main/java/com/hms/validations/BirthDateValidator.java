package com.hms.validations;

import java.time.LocalDate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * ConstraintValidator<Annotation, FieldType> → links annotation with the field
 * 
 * isValid() → returns true if value passes validation.
 */

public class BirthDateValidator implements ConstraintValidator<ValidBirthDate, LocalDate> {

	@Override
	public boolean isValid(LocalDate birthDate, ConstraintValidatorContext context) {
		/**
		 * null checks can be handled by @NotNull separately
		 */
		if (birthDate == null) {
			return true;
		}
		/**
		 * Birthdate must not be in the future
		 */
		return !birthDate.isAfter(LocalDate.now());
	}

}
