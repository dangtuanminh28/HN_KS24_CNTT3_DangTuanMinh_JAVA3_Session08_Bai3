package ra.edu.bai3.model.dto;

import jakarta.validation.constraints.NotNull;
import ra.edu.bai3.validation.ValidWithdraw;

public class WithdrawDto {

    @NotNull(message = "Số tiền ko đc để trống")
    @ValidWithdraw
    private Long withdrawAmount;

    public WithdrawDto() {}

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}