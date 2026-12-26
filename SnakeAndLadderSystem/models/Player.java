package models;

public class Player {
    private String name;
    private Character symbol;
    private Position position;

    public Player(String name, Character symbol){
        this.name = name;
        this.symbol = symbol;
        this.position = new Position(1, 1);
    }

    public Position getPosition(){
        return this.position;
    }

    public void setPosition(Position position){
        this.position = position;
    }

    public Character getSymbol(){
        return this.symbol;
    }

    public String getName(){
        return this.name;
    }
}