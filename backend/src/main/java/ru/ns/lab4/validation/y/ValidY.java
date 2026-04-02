package ru.ns.lab4.validation.y;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = YValidator.class)
public @interface ValidY {
    String message() default "y must be greater than -3 and less than 3";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
