package com.demo.Wallet.Service;

import com.demo.Wallet.Model.OTP;
import com.demo.Wallet.Repo.OTPRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OTPService {

    private final OTPRepo otpRepo;

    public String generateOTP(String userId){

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        OTP otpObj = OTP.builder()
                .userId(userId)
                .otp(otp)
                .expiryTime(System.currentTimeMillis() + 300000) // 5 minutes
                .build();

        otpRepo.save(otpObj);

        return otp;
    }

    public boolean verifyOTP(String userId,String otp){

        OTP otpData = otpRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("OTP not found"));
        if(!Objects.equals(otp, otpData.getOtp())){
            throw new RuntimeException("Invalid OTP");
        }
        if(System.currentTimeMillis() > otpData.getExpiryTime()){
            throw new RuntimeException("OTP expired");
        }

        return otpData.getOtp().equals(otp);
    }
}
