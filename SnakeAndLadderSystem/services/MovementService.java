package services;

import models.Board;
import models.Player;
import models.Position;

public class MovementService {
    public static boolean move(Board board, int outcome) {
        Player currentPlayer = board.getCurrentPlayer();

        int currentNum = posToNum(currentPlayer.getPosition());
        if(currentNum + outcome > 100){
            System.out.println("Move Skipped");
            return false;
        }
        int nextNum = currentNum + outcome;
        if(nextNum == 100){
            System.out.println("Player Wins");
            return true;
        }


        // Convert number back to position
        Position nextPos = numToPosition(nextNum);

        if(board.containsSnake(nextPos)){
            nextPos = board.getSnake(nextPos).getTail();
            System.out.println("Snake Bitten " + board.getCurrentPlayer().getName());
        }
        if(board.containsLadder(nextPos)){
            nextPos = board.getLadder(nextPos).getTop();
            System.out.println("Got Ladder "  + board.getCurrentPlayer().getName());
        }

        currentPlayer.setPosition(nextPos);
        return false;
    }


    public static Position numToPosition(int number) {
        int x = (number - 1) / 10 + 1;
        int y = (number - 1) % 10 + 1;
        return new Position(x, y);
    }

    private static int posToNum(Position position) {
        int x = position.x;
        int y = position.y;
        return (x - 1) * 10 + y;
    }

}