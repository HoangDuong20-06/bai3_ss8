package org.restaurant.bai3_ss8.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.restaurant.bai3_ss8.validator.MultipleOfTenThousandValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOfTenThousand {

    String message() default
            "Số tiền rút phải >= 50.000 và là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
