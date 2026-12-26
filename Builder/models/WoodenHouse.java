package models;

public class WoodenHouse {
    private String woodenWall;
    private String woodenRoof;
    private String woodenFloor;

    public void setWoodenWall(String woodenWall){
        this.woodenWall = woodenWall;
    }

    public void setWoodenRoof(String woodenRoof){
        this.woodenRoof = woodenRoof;
    }

    public void setWoodenFloor(String woodenFloor){
        this.woodenFloor = woodenFloor;
    }

    @Override
    public String toString() {
        return "WoodenHouse(wall = " + woodenWall + ", roof = " + woodenRoof + ", floor = " + woodenFloor + ")";
    }
}