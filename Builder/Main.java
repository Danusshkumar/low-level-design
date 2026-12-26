import services.*;
import models.*;

public class Main {
    public static void main(String[] args){
        WoodenHouseBuilder wb = new WoodenHouseBuilder();
        WoodenHouse wh = wb.setFloor("Wooden Floor")
        .setRoof("Wooden Roof")
        .setWall("Wooden Wall")
        .build();

        ConcreteHouseBuilder cb = new ConcreteHouseBuilder();
        ConcreteHouse ch = cb.setFloor("Concrete Floor")
        .setRoof("Concrete Roof")
        .setWall("Concrete Wall")
        .build();

        System.out.println(wh);
        System.out.println(ch);
    }
}