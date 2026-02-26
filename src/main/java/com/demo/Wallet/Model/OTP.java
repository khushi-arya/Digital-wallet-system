package com.demo.Wallet.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "OTP")
public class OTP {
    @Id
    private String id;
    private String userId;
    private String otp;
    private long expiryTime;
}

