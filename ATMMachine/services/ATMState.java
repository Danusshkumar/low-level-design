package services;


public interface ATMState {
    public boolean withdraw(int amount);
    public boolean deposit(int amount);
    public boolean inquiry();
    public boolean login(int accountNo, int pin);
    public void logout();
    public void insertCard();
    public void removeCard();
}