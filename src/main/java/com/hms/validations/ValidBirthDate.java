package com.hms.validations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = BirthDateValidator.class) // The class that implements validation logic
@Target({ ElementType.FIELD }) // We will use this on fields
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidBirthDate {
	
	String message() default "Birth date cannot be in the future";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
