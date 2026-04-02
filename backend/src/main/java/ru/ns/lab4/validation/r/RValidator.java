package ru.ns.lab4.validation.r;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RValidator implements ConstraintValidator<ValidR, Double> {
    @Override
    public boolean isValid(Double r, ConstraintValidatorContext context) {
        if (r == null) return true;
        return r == Math.floor(r) && r >= 1 && r <= 5 && !r.isInfinite() && !r.isNaN();
    }
}
