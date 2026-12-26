package controller;

import models.Account;
import services.ATMState;
import services.AuthService;
import services.CashManager;
import services.IdleState;

public class ATM {
    private Account currentAccount;
    private CashManager cashManager = CashManager.getCashManager();
    private AuthService authService = AuthService.getAuthService();
    private ATMState currenState = new IdleState(this, cashManager, authService);

    public void setCurrentState(ATMState atmState){
        this.currenState = atmState;
    }

    public void setCurrentAccount(Account account){
        this.currentAccount = account;
    }

    public Account getCurrentAccount(){
        return currentAccount;
    }

    public boolean withdraw(int amount){
        return currenState.withdraw(amount);
    }

    public boolean deposit(int amount){
        return currenState.deposit(amount);
    }

    public boolean inquiry(){
        return currenState.inquiry();
    }

    public void removeCard(){
        currenState.removeCard();
    }

    public void insertCard(){
        currenState.insertCard();
    }

    public boolean login(int accountNo, int pin){
        return currenState.login(accountNo, pin);
    }

    public void logout(){
        currenState.logout();
    }
}