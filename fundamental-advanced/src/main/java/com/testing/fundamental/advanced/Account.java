package com.testing.fundamental.advanced;

import ch.qos.logback.core.model.ModelUtil;

import java.util.AbstractCollection;

public class Account {

    private double balance;
    private String accountNumber;
    private String ownerName;

    public Account(double balance, String accountNumber, String ownerName) {
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public boolean transfer(Account recipient, double amount){
        if (amount <= 0){
            return false;
        }
        if (amount > this.balance){
            return false;
        }
        if (this.accountNumber.length() != 26 || recipient.getAccountNumber().length() != 26){
            return  false;
        }

        this.balance -= amount;
        recipient.balance += amount;
        return true;
    }
}
