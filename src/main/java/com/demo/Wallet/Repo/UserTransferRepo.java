package com.demo.Wallet.Repo;

import com.demo.Wallet.Model.UserTransaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserTransferRepo extends MongoRepository<UserTransaction, String> {
    List<UserTransaction> findByUserId(String userId);
}
