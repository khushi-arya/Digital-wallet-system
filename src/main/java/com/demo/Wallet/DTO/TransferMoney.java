package com.demo.Wallet.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NonNull;

@Data
public class TransferMoney {
    @NotBlank
    private String from;
    @NotBlank
    private String to;
    private Double balance;
}
