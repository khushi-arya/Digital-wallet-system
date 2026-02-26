package com.demo.Wallet.Service;

import com.demo.Wallet.DTO.*;
import com.demo.Wallet.Exception.InsufficientBalanceException;
import com.demo.Wallet.Exception.InvalidTransferException;
import com.demo.Wallet.Exception.UserNotFoundException;
import com.demo.Wallet.Model.User;
import com.demo.Wallet.Model.UserTransaction;
import com.demo.Wallet.Repo.UserRepo;
import com.demo.Wallet.Repo.UserTransferRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    @Autowired
    private final UserRepo userRepo;

    @Autowired
    private UserTransferRepo userTransferRepo;

    @Autowired
    private OTPService otpService;

    private final PasswordEncoder passwordEncoder;
    private User sendUserById(String id){
        Optional<User> user = userRepo.findById(id);
        return user.orElse(null);
    }
    public User registerUser(RegisterUser registerUser) {
        User newUser = User.builder()
                .name(registerUser.getName())
                .balance(0.0)
                .pin(passwordEncoder.encode(registerUser.getPin()))
                .build();
        return userRepo.save(newUser);
    }
    public void getUserTransactionById(String userid , String type , double Amount) {
       UserTransaction userTransaction = UserTransaction.builder()
               .userId(userid)
               .amount(Amount)
               .type(type).build();
        userTransferRepo.save(userTransaction);
    }

    public void addMoney(RequestMoney requestMoney) {
       User balance = sendUserById(requestMoney.getId());
       if(balance == null){
           throw  new UserNotFoundException();
       }
       balance.setBalance(balance.getBalance() + requestMoney.getBalance());
       getUserTransactionById(requestMoney.getId(),"ADD",requestMoney.getBalance());
       userRepo.save(balance);
    }

    public void deductMoney(RequestMoney requestMoney) {
        User balance = sendUserById(requestMoney.getId());
        balance.setBalance(balance.getBalance() - requestMoney.getBalance());
        getUserTransactionById(requestMoney.getId(),"DEDUCT",requestMoney.getBalance());
        userRepo.save(balance);
    }

    public String checkBalance(CheckAccount checkAccount) {
        User checkBalance = sendUserById(checkAccount.getId());
        if(checkBalance == null){
            throw new InsufficientBalanceException();
        }
        return checkBalance.getBalance().toString();
    }

    public List<UserTransaction> checkHistory(CheckAccount checkAccount) {
          User checkUser = sendUserById(checkAccount.getId());
          if (checkUser.getId() == null){
               throw  new UserNotFoundException();
          }
          return userTransferRepo.findByUserId(checkUser.getId());
    }

    public String sendMoney(TransferMoney transferMoney) {
        User from = sendUserById(transferMoney.getFrom());
        User to = sendUserById(transferMoney.getTo());
        if(from == null || to == null){
            throw new UserNotFoundException();
        }
        if(from.getId().equals(to.getId())){
            throw new InvalidTransferException();
        }
        double amount = transferMoney.getBalance();

        if(from.getBalance() < amount){
            throw new InsufficientBalanceException();
        }
        from.setBalance(from.getBalance() - amount);
        userRepo.save(from);
        to.setBalance(to.getBalance() + amount);
        userRepo.save(to);
        getUserTransactionById(from.getId(),"SEND", amount);
        getUserTransactionById(to.getId(),"RECEIVE", amount);
        return from.getBalance().toString();
    }

    public String login(LoginRequest loginRequest){
        User user = userRepo.findById(loginRequest.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if(!passwordEncoder.matches(loginRequest.getPin(), user.getPin())){
            throw new RuntimeException("Invalid PIN");
        }
        String otp = otpService.generateOTP(user.getId());
        return "OTP generated: " + otp; // later send via SMS/email
    }

    public String verifyOTP(VerifyOTPRequest request){
        boolean valid = otpService.verifyOTP(request.getId(),request.getOtp());
        if(valid){
            return "Login Successful";
        }
        return "Invalid OTP";
    }
}
