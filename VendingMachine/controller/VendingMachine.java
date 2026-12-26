package controller;

import enums.*;
import models.*;
import services.*;

public class VendingMachine {
    private VMState vmState;
    public int currentAmt;
    public Product currentProduct;
    private static Inventory inventory;
    private static VendingMachine vendingMachine = new VendingMachine();

    private VendingMachine(){
        vmState = new IdleState(this);
        inventory = new Inventory();
        currentAmt = 0;
    }

    public void setState(VMState state){
        this.vmState = state;
    }

    public static VendingMachine getVendingMachine(){
        return vendingMachine;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public boolean selectProduct(String code){
        return vmState.selectProduct(code);
    }

    public void insertCoin(Coin coin){
        vmState.insertCoin(coin);
    }

    public void dispenseProduct(){
        vmState.dispenseProduct();
    }

    public void reset(){
        vmState = new IdleState(this);
        currentAmt = 0;
    }

    public void refundBalance(){
        System.out.println("Refunding: " + currentAmt);
        currentAmt = 0;
    } 

    public boolean enoughAmount(){
        return currentProduct.price <= currentAmt;
    }

}