package org.restaurant.bai3_ss8.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.restaurant.bai3_ss8.annotation.MultipleOfTenThousand;

public class WithdrawRequestDto {

    @NotNull(message = "Số tiền không được null")
    @Min(value = 50000, message = "Số tiền phải ≥ 50.000 VNĐ")
    @MultipleOfTenThousand(message = "Số tiền phải là bội số của 10.000 VNĐ")
    private Long withdrawAmount;

    public WithdrawRequestDto() {}

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
