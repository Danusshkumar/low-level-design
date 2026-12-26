package services;

public class DiceRollService {
    public static int rollDice(){
        return (int)(Math.random() * 6) + 1;
    }
}