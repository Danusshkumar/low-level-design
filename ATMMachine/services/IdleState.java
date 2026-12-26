package services;

import controller.ATM;

public class IdleState implements ATMState {

    private ATM atm;
    private CashManager cashManager;
    private AuthService authService;

    public IdleState(ATM atm, CashManager cashManager, AuthService authService){
        this.atm = atm;
        this.cashManager = cashManager;
        this.authService = authService;

    }

    @Override
    public boolean withdraw(int amount){
        System.out.println("Please Insert Your Card");
        return false;
    }

    @Override
    public boolean deposit(int amount){
        System.out.println("Please Insert Your Card");
        return false;
    }

    @Override
    public boolean inquiry(){
        System.out.println("Please Insert Your Card");
        return false;
    }

    @Override
    public void insertCard(){
        System.out.println("Card Inserted");
        atm.setCurrentState(new CardInsertedState(atm, cashManager, authService));
    }

    @Override
    public void removeCard(){
        System.out.println("No Card Inserted");
    }

    @Override
    public boolean login(int accountNo, int pin){
        System.out.println("Please Insert Your Card to Continue");
        return false;
    }

    @Override
    public void logout(){
        System.out.println("Please Insert Your Card to Continue");
    }
}