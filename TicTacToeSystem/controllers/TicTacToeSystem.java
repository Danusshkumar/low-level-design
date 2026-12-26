package controllers;

import java.util.Optional;

import enums.GameState;
import enums.Symbol;
import models.Game;
import models.Player;
import services.ScoreBoard;
import services.WinCheckingService;

public class TicTacToeSystem {

    private static TicTacToeSystem ticTacToeSystem = new TicTacToeSystem();
    private ScoreBoard scoreBoard = ScoreBoard.getInstance();
    private GameState gameState = GameState.NOT_STARTED;
    private Game currentGame = new Game();
    private Symbol currentSymbol = Symbol.SYMBOLX;

    private TicTacToeSystem(){

    }

    public void setPlayer1(String playerName){
        Player player = new Player(playerName, Symbol.SYMBOLX);
        if(gameState ==  GameState.IN_PROGRESS){
            System.out.println("Can't change the players in middle of game");
            return;
        }
        this.currentGame.setPlayer1(player);
    }

    public void setPlayer2(String playerName){
        Player player = new Player(playerName, Symbol.SYMBOLO);
        if(gameState ==  GameState.IN_PROGRESS){
            System.out.println("Can't change the players in middle of game");
            return;
        }
        this.currentGame.setPlayer2(player);
    }

    public static TicTacToeSystem getInstance(){
        return ticTacToeSystem;
    }

    private void announceWinner(){
        System.out.println("Winner is: " + currentGame.getWinner());
    }

    private void announceDraw(){
        System.out.println("Match draw bhai");
    }

    private void resetGame(){
        this.currentGame = new Game();
        this.gameState = GameState.NOT_STARTED;
    }

    private boolean bothPlayersSet(){
        return (this.currentGame.getPlayer1() != null &&
        this.currentGame.getPlayer2() != null);
    }

    public void displayScores(){
        scoreBoard.displayScores();
    }

    public void printBoard(){
        currentGame.getBoard().printBoard();
    }

    public void play(int row, int col){
        if(!bothPlayersSet()){
            System.out.println("Set Both players to continue");
            return;
        }
        if(gameState != GameState.IN_PROGRESS)
            gameState = GameState.IN_PROGRESS;
        boolean isSuccess = this.currentGame.getBoard().fillCell(currentSymbol, row, col);
        if(!isSuccess) return;
        if(currentSymbol.equals(Symbol.SYMBOLX)){
            currentSymbol = Symbol.SYMBOLO;
        }
        else {
            currentSymbol = Symbol.SYMBOLX;
        }
        Optional<Player> optionalPlayer = WinCheckingService.checkWin(currentGame);
        if(optionalPlayer.isPresent()){
            currentGame.setWinner(optionalPlayer.get());
            scoreBoard.addGame(currentGame);
            scoreBoard.updateWin(optionalPlayer.get());
            this.announceWinner();
            this.resetGame();
            return;
        }
        if(WinCheckingService.boardFilled(currentGame)){
            scoreBoard.addGame(currentGame);
            this.announceDraw();
            this.resetGame();
            return;
        }
    }

}