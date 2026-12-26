package services;

import enums.Coin;


public interface VMState {
    public boolean selectProduct(String code);
    public void insertCoin(Coin coin);
    public void dispenseProduct();
}