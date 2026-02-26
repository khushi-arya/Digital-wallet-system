package com.demo.Wallet.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RequestMoney {
    private String id;
    @NotNull(message = "Balance cannot be null")
    @Positive(message = "Balance must be greater than 0")
    private Double balance;


}
