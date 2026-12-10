package io.spring.application.user;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Constraint(validatedBy = PasswordBytesValidator.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordBytesConstraint {
  String message() default "is too long (maximum is 72 bytes)";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};
}
