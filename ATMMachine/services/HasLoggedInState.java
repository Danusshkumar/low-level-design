package services;

import controller.ATM;
import models.Account;
import models.Transaction;
import enums.TransactionType;

public class HasLoggedInState implements ATMState {

    private ATM atm;
    private CashManager cashManager;
    private AuthService authService;
    private Account currentAccount;

    public HasLoggedInState(ATM atm, CashManager cashManager, AuthService authService){
        this.atm = atm;
        this.currentAccount = atm.getCurrentAccount();
        this.cashManager = cashManager;
        this.authService = authService;

    }

    @Override
    public boolean withdraw(int amount){
        if(cashManager.cashAvailable(amount)){
            if(currentAccount.withdraw(amount)){
                cashManager.withdrawCash(amount);
                return true;
            }
            return false;
        }
        System.out.println("Not Enough Cash");
        currentAccount.addTransaction(new Transaction(
            amount, TransactionType.WITHDRAW, amount, false
        ));
        return false;
    }

    @Override
    public boolean deposit(int amount){
        if(currentAccount.deposit(amount)){
            cashManager.addCash(amount);
        }
        return true;
    }

    @Override
    public boolean inquiry(){
        return currentAccount.inquiry();
    }


    @Override
    public void insertCard(){
        System.out.println("Card already inserted");
    }

    @Override
    public void removeCard(){
        System.out.println("Please logout to remove the card");
    }

    @Override
    public boolean login(int accountNo, int pin){
        System.out.println("Already Logged In");
        return false;
    }

    @Override
    public void logout(){
        atm.setCurrentState(new CardInsertedState(atm, cashManager, authService));
        System.out.println("Logged out successfully");
    }
}