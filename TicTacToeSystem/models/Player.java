package models;

import enums.Symbol;

public class Player {
    String name;
    Symbol symbol;

    public Player(String name, Symbol symbol){
        this.name = name;
        this.symbol = symbol;
    }

    @Override
    public boolean equals(Object player2){
        Player secondPlayer = (Player) player2;
        return this.name.equals(secondPlayer.name);
    }

    @Override
    public int hashCode(){
        return name.hashCode();
    }

    @Override
    public String toString(){
        return name;
    }
}