package com.demo.Wallet.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CheckAccount {
    @Pattern(regexp = "^[1-9][0-9]*$", message = "Must be a positive number")
    private String id;
}
