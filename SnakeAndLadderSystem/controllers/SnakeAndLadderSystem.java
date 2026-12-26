package controllers;

import models.Board;
import models.Ladder;
import models.Snake;

public class SnakeAndLadderSystem {
    private Board board = new Board();
    private static SnakeAndLadderSystem snakeAndLadderSystem = new SnakeAndLadderSystem();

    private SnakeAndLadderSystem(){

    }

    public static SnakeAndLadderSystem getInstance(){
        return snakeAndLadderSystem;
    }
    
    public void addPlayer(String name){
        board.addPlayer(name);
        System.out.println("Player " + name + " Added");
    }

    public void addSnake(Snake snake){
        board.addSnake(snake);
        System.out.println("Snake added");
    }

    public void addLadder(Ladder ladder){
        board.addLadder(ladder);
        System.out.println("Ladder added");
    }

    public void start(){
        board.startGame();
    }
}