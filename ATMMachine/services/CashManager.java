package services;

public class CashManager {

    private static CashManager cashManager = new CashManager(1000);
    private int availableCash;

    private CashManager(int amt){
        this.availableCash = amt;
    }

    public void addCash(int amount){
        availableCash += amount;
    }

    public void withdrawCash(int amount){
        availableCash -= amount;
    }

    public boolean cashAvailable(int amount){
        return availableCash >= amount;
    }

    public static CashManager getCashManager(){
        return cashManager;
    }
}