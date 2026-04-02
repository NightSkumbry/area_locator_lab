package ru.ns.lab4.validation.x;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class XValidator implements ConstraintValidator<ValidX, Double> {
    @Override
    public boolean isValid(Double x, ConstraintValidatorContext context) {
        if (x == null) return false;
        return x == Math.floor(x) && x >= -3 && x <= 5 && !x.isInfinite() && !x.isNaN();
    }
}
