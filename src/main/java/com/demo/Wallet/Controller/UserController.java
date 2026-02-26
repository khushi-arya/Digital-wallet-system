package com.demo.Wallet.Controller;

import com.demo.Wallet.DTO.*;
import com.demo.Wallet.Model.User;
import com.demo.Wallet.Model.UserTransaction;
import com.demo.Wallet.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("User")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody RegisterUser registerUser) {
       return userService.registerUser(registerUser);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addMoney(@RequestBody RequestMoney requestMoney) {
        userService.addMoney(requestMoney);
        return ResponseEntity.ok("success");
    }

    @PostMapping("/deduct")
    public ResponseEntity<String> deductMoney(@RequestBody RequestMoney requestMoney
                                              ) {
        userService.deductMoney(requestMoney);
        return ResponseEntity.ok("success");
    }

    @GetMapping("/checkBalance")
    public ResponseEntity<String> checkBalance(@RequestBody CheckAccount  checkAccount) {
        return ResponseEntity.ok(userService.checkBalance(checkAccount));
    }

    @PostMapping("/transferMoney")
    public ResponseEntity<String> sendMoney(@RequestBody TransferMoney transferMoney){
         return ResponseEntity.ok(userService.sendMoney(transferMoney));
    }

    @GetMapping("/history")
    public List<UserTransaction> checkHistory(@RequestBody CheckAccount checkAccount) {
        return userService.checkHistory(checkAccount);
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request){
        return ResponseEntity.ok(userService.login(request));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOTP(@RequestBody VerifyOTPRequest request){
        return ResponseEntity.ok(userService.verifyOTP(request));
    }
}
