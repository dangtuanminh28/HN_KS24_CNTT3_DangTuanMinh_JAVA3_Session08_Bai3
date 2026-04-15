package ra.edu.bai3.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Documented
@Constraint(validatedBy = WithdrawValidator.class)
public @interface ValidWithdraw {
    String message() default "Số tiền phải từ 50.000đ và là bội số của 10.000đ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}