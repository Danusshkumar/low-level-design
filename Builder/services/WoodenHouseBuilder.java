package services;

import models.WoodenHouse;

public class WoodenHouseBuilder {
    private WoodenHouse woodenHouse = new WoodenHouse();

    public WoodenHouseBuilder setFloor(String floor){
        woodenHouse.setWoodenFloor(floor);
        return this;
    }

    public WoodenHouseBuilder setRoof(String roof){
        woodenHouse.setWoodenRoof(roof);
        return this;
    }

    public WoodenHouseBuilder setWall(String wall){
        woodenHouse.setWoodenWall(wall);
        return this;
    }

    public WoodenHouse build(){
        return woodenHouse;
    }
}