package services;

import java.util.Optional;

import enums.Symbol;
import models.Board;
import models.Game;
import models.Player;

public class WinCheckingService {
    public static Optional<Player> checkWin(Game game){
        Board board = game.getBoard();
        int size = board.getSize();
        for(int i = 0;i<size;i++){
            int player1Count = 0;
            int player2Count = 0;
            for(int j = 0;j<size;j++){
                if(board.getCell(i, j).getSymbol() == Symbol.SYMBOLX){
                    player1Count++;
                }
                else if(board.getCell(i, j).getSymbol() == Symbol.SYMBOLO){
                    player2Count++;
                }
            }
            if(player1Count == size){
                return Optional.of(game.getPlayer1());
            }
            else if(player2Count == size){
                return Optional.of(game.getPlayer2());
            }
        }

        for(int i = 0;i<size;i++){
            int player1Count = 0;
            int player2Count = 0;
            for(int j = 0;j<size;j++){
                if(board.getCell(j, i).getSymbol() == Symbol.SYMBOLX){
                    player1Count++;
                }
                else if(board.getCell(j, i).getSymbol() == Symbol.SYMBOLO){
                    player2Count++;
                }
            }
            if(player1Count == size){
                return Optional.of(game.getPlayer1());
            }
            else if(player2Count == size){
                return Optional.of(game.getPlayer2());
            }
        }

        {
            int player1Count = 0;
            int player2Count = 0;
            for(int i = 0;i<size;i++){
                if(board.getCell(i, i).getSymbol() == Symbol.SYMBOLX){
                    player1Count++;
                }
                else if(board.getCell(i, i).getSymbol() == Symbol.SYMBOLO){
                    player2Count++;
                }
            }
            if(player1Count == size)    return Optional.of(game.getPlayer1());
            else if(player2Count == size)   return Optional.of(game.getPlayer2());
        }

        {
            int player1Count = 0;
            int player2Count = 0;
            for(int i = 0;i<size;i++){
                if(board.getCell(i, size - 1 - i).getSymbol() == Symbol.SYMBOLX){
                    player1Count++;
                }
                else if(board.getCell(i, size - 1 - i).getSymbol() == Symbol.SYMBOLO){
                    player2Count++;
                }
            }
            if(player1Count == size)    return Optional.of(game.getPlayer1());
            else if(player2Count == size)   return Optional.of(game.getPlayer2());
        }
        return Optional.empty();
    }

    public static boolean boardFilled(Game game){
        Board board = game.getBoard();
        return board.isFilled();
    }
}