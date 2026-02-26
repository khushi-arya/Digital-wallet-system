package com.demo.Wallet.Exception;


public class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException() {
        super("not enough balance");
    }
}
