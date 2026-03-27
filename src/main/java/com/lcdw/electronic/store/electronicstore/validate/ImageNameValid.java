package com.lcdw.electronic.store.electronicstore.validate;
import com.lcdw.electronic.store.electronicstore.validate.ImageNameValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ImageNameValidator.class)
public @interface ImageNameValid
{
    String message() default "Invalid user!!!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}