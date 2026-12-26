package services;

import models.ConcreteHouse;

public class ConcreteHouseBuilder {
    private ConcreteHouse concreteHouse = new ConcreteHouse();

    public ConcreteHouseBuilder setFloor(String floor){
        concreteHouse.setFloor(floor);
        return this;
    }

    public ConcreteHouseBuilder setRoof(String roof){
        concreteHouse.setRoof(roof);
        return this;
    }

    public ConcreteHouseBuilder setWall(String wall){
        concreteHouse.setWall(wall);
        return this;
    }

    public ConcreteHouse build(){
        return concreteHouse;
    }
}