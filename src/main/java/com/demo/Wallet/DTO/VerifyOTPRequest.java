package com.demo.Wallet.DTO;

import lombok.Data;

@Data
public class VerifyOTPRequest {

    private String id;
    private String otp;
}
