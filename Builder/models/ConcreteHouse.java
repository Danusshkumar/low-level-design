package models;

public class ConcreteHouse {
    private String wall;
    private String roof;
    private String floor;

    public void setWall(String wall){
        this.wall = wall;
    }

    public void setRoof(String roof){
        this.roof = roof;
    }

    public void setFloor(String floor){
        this.floor = floor;
    }

    @Override
    public String toString() {
        return "ConcreteHouse(wall = " + wall + ", roof = " + roof + ", floor = " + floor + ")";
    }
}