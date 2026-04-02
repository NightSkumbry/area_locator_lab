package ru.ns.lab4.validation.y;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class YValidator implements ConstraintValidator<ValidY, Double> {
    @Override
    public boolean isValid(Double y, ConstraintValidatorContext context) {
        if (y == null) return true;
        return y > -3 && y < 3 && !y.isInfinite() && !y.isNaN();
    }
}