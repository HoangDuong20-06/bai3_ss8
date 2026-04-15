package org.restaurant.bai3_ss8.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.restaurant.bai3_ss8.annotation.MultipleOfTenThousand;

public class MultipleOfTenThousandValidator
        implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public boolean isValid(Long amount, ConstraintValidatorContext context) {

        if (amount == null) {
            return true;
        }

        return amount % 10_000 == 0;
    }
}
