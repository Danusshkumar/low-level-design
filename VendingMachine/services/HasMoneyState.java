package services;
import enums.Coin;
import controller.VendingMachine;


public class HasMoneyState implements VMState {

    VendingMachine vendingMachine;

    HasMoneyState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }

    @Override
     public boolean selectProduct(String code) {
        System.out.println("Product already selected");
        return false;
    }

    @Override
    public void insertCoin(Coin c){
        System.out.println("Already have enough money");
    }

    @Override
    public void dispenseProduct(){
        System.out.println("Dispensing product ...");
        vendingMachine.currentAmt -= vendingMachine.currentProduct.price;
        if(vendingMachine.currentAmt > 0)   vendingMachine.refundBalance();
        vendingMachine.setState(new IdleState(vendingMachine));
    }
}