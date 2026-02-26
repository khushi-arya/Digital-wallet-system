package com.demo.Wallet.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<UserNotFoundException> getUserNotFoundException(){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new UserNotFoundException());
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<InsufficientBalanceException> getInsufficientBalanceException(){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new InsufficientBalanceException());
    }

    @ExceptionHandler(InvalidTransferException.class)
   public ResponseEntity<InvalidTransferException> getInvalidTransferException(){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new InvalidTransferException());
    }

}
