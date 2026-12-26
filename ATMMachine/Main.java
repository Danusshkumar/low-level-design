import controller.ATM;

public class Main {
    public static void main(String[] args){
        ATM atm = new ATM();
        atm.deposit(500);

        atm.insertCard();
        atm.login(0, 0);
        atm.withdraw(500);

        atm.insertCard();
        atm.login(1, 11);
        atm.inquiry();
        atm.deposit(1000);
        atm.inquiry();
        atm.withdraw(3000);
        atm.inquiry();
        atm.withdraw(2000);
        atm.inquiry();
        atm.withdraw(10);

        atm.logout();
        atm.removeCard();
    }
}