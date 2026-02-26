package com.demo.Wallet.Exception;

public class InvalidTransferException extends RuntimeException{
    public InvalidTransferException() {
        super("Insufficient balance");
    }

}
