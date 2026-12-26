package services;

import controller.ATM;

public class CardInsertedState implements ATMState {
    
    private ATM atm;
    private CashManager cashManager;
    private AuthService authService;

    public CardInsertedState(ATM atm, CashManager cashManager, AuthService authService){
        this.atm = atm;
        this.cashManager = cashManager;
        this.authService = authService;
    }

    @Override
    public boolean withdraw(int amount){
        System.out.println("Please Login to Continue");
        return false;
    }

    @Override
    public boolean deposit(int amount){
        System.out.println("Please Login to Continue");
        return false;
    }

    @Override
    public boolean inquiry(){
        System.out.println("Please Login to Continue");
        return false;
    }

    @Override
    public void insertCard(){
        System.out.println("Card Already Inserted");
    }

    @Override
    public void removeCard(){
        System.out.println("Card Removed");
        atm.setCurrentState(new IdleState(atm, cashManager, authService));
    }

    @Override
    public void logout(){
        System.out.println("Not logged in yet");
    }

    @Override
    public boolean login(int accountNo, int pin){
        if(authService.isAuthenticated(accountNo, pin)){
            atm.setCurrentAccount(authService.getAccount(accountNo, pin));
            System.out.println("Logged In");
            atm.setCurrentState(new HasLoggedInState(atm, cashManager, authService));
            return true;
        }
        System.out.println("Invalid Credentials");
        return false;
    }
}