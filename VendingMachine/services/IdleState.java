package services;
import enums.Coin;
import controller.VendingMachine;

public class IdleState implements VMState {

    VendingMachine vendingMachine;

    public IdleState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }

    @Override
     public boolean selectProduct(String code) {
        if(!vendingMachine.getInventory().isAvailable(code)){
            System.out.println("Out of Stock");
            return false;
        }
        vendingMachine.currentProduct = vendingMachine.getInventory().getProduct(code);
        vendingMachine.setState(new ReadyState(vendingMachine));
        return true;
    }

    @Override
    public void insertCoin(Coin c){
        System.out.println("Product not selected");
    }

    @Override
    public void dispenseProduct(){
        System.out.println("Product not selected");
    }

}