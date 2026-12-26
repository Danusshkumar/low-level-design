package services;
import enums.Coin;
import controller.VendingMachine;


public class ReadyState implements VMState {

    VendingMachine vendingMachine;

    ReadyState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }

    @Override
     public boolean selectProduct(String code) {
        System.out.println("Product already selected");
        return false;
    }

    @Override
    public void insertCoin(Coin c){
        if(vendingMachine.enoughAmount()){
            System.out.println("Already have sufficient amount");
        }

        vendingMachine.currentAmt += c.getValue();
        if(vendingMachine.enoughAmount()){
            vendingMachine.setState(new HasMoneyState(vendingMachine));
        }
    }

    @Override
    public void dispenseProduct(){
        System.out.println("Insufficient Amount");
    }

}