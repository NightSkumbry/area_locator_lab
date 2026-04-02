package ru.ns.lab4.validation.x;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = XValidator.class)
public @interface ValidX {
    String message() default "x must be an integer between -3 and 5";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}