package com.demo.Wallet.Repo;

import com.demo.Wallet.Model.OTP;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OTPRepo extends MongoRepository<OTP,String> {
    Optional<OTP> findByUserId(String userId);
}
