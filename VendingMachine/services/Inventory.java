package services;
import models.Product;
import java.util.Map;
import java.util.HashMap;


public class Inventory {
    private Map<String, Product> productMap = new HashMap<>();
    private Map<String, Integer> stockMap = new HashMap<>();

    public boolean isAvailable(String code) {
        return stockMap.get(code) > 0;
    }

    public boolean addProduct(String code, String name, int price, int quantity){
        productMap.put(code, new Product(code, name, price));
        stockMap.put(code, quantity);
        return true;
    }

    public Product getProduct(String code){
        return productMap.get(code);
    }

    public void reduceQuantity(String code){
        stockMap.put(code, stockMap.get(code) - 1);
    }
}