package ra.edu.bai3.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class WithdrawValidator implements ConstraintValidator<ValidWithdraw, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return value >= 50000 && value % 10000 == 0;
    }
}