package accounts.impl;

import accounts.BankAccount;

import java.util.UUID;

public class SBIAccount implements BankAccount{
    private int balance;
    private String accountNumber;
    private String password;
    public String name;
    public static double rateOfInterest;


    public SBIAccount(int balance, String password, String name){
        this.accountNumber = UUID.randomUUID().toString();
        this.balance = balance;
        this.password = password;
        this.name = name;

    }

    @Override
    public int checkBalance(String password) {
        if(password.equals(this.password))
            return this.balance;
        return -1;
    }

    @Override
    public String accountNumber() {
        return this.accountNumber;
    }

    @Override
    public String addMoney(int money) {
        this.balance = this.balance + money;
        String message = " has been added to the account " + accountNumber+" "+"total balance is " + balance;
        return message;
    }

    @Override
    public String withdrawMoney(int money, String password) {

        if (!password.equals(this.password)) {
            return "Wrong Password";
        }

        if (money > this.balance) {
            return "Insufficient Balance";
        }

        this.balance = this.balance - money;
        return "Money withdraw successfully, Remaining balance is " + this.balance;
    }


    @Override
    public String changePassword(String oldPassword, String newPassword) {
        if(!oldPassword.equals(this.password)){
            return "Wrong Password";
        }
        this.password = newPassword;
        return "Password Change Successfully";
    }

    @Override
    public double calculateTotalInterest(int years) {
        return this.balance*rateOfInterest*years;
    }
}