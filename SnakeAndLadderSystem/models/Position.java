package models;

import java.util.Objects;

public class Position {
    public int x;
    public int y;
    public Position(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o2){
        Position p2 = (Position) o2;
        return this.x == p2.x && this.y == p2.y;
    }

    @Override
    public int hashCode(){
        return Objects.hash(x, y);
    }
}