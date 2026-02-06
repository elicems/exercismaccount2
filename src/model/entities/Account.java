package model.entities;

import model.exceptions.DomainException;

public class Account {
    private Integer numberAccount;
    private String holder;
    private Double balance;
    private Double withdrawLimit;

    public Account(){
    }

    public Account(Integer numberAccount, String holder, Double balance, Double withdrawLimit) {
        this.numberAccount = numberAccount;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Integer getNumberAccount() {
        return numberAccount;
    }

    public void setNumberAccount(Integer numberAccount) {
        this.numberAccount = numberAccount;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(Double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }
    public void deposit(Double amount){
        balance += amount;
    }
    public void withdraw(Double amount){
        if(amount > balance){
            throw new DomainException("Error: You do not have sufficient funds");
        }
        if(amount > withdrawLimit){
            throw new DomainException("Error: The amount exceeds withdraw limits");
        }
        balance -= amount;
    }

}
