import controller.*;
import enums.*;
import services.*;

public class Main {
    public static void main(String[] args){
        VendingMachine vendingMachine = VendingMachine.getVendingMachine();
        Inventory vendingMachineInventory = vendingMachine.getInventory();
        vendingMachineInventory.addProduct("A1", "Coke", 10, 2);
        vendingMachineInventory.addProduct("A2", "Tooth Paste", 40, 1);
        
        vendingMachine.selectProduct("A1");
        vendingMachine.insertCoin(Coin.FIVE);
        vendingMachine.insertCoin(Coin.TWO);
        vendingMachine.insertCoin(Coin.TWO);
        vendingMachine.insertCoin(Coin.TWO);

        vendingMachine.insertCoin(Coin.TEN);

        vendingMachine.dispenseProduct();

        vendingMachine.selectProduct("A2");
        vendingMachine.insertCoin(Coin.TWENTY);
        vendingMachine.dispenseProduct();
        
        vendingMachine.insertCoin(Coin.TWENTY);
        vendingMachine.dispenseProduct();
        
        vendingMachine.dispenseProduct();
        vendingMachine.insertCoin(Coin.FIVE);
    }
}