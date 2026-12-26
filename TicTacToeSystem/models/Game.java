package models;

public class Game {
    private Board board;
    private Player winner;
    private Player player1;
    private Player player2;

    public Game(){
        this.board = new Board(3);
    }

    public void setWinner(Player player){
        this.winner = player;
    }

    public Player getWinner(){
        return this.winner;
    }

    public Player getPlayer1(){
        return this.player1;
    }

    public Player getPlayer2(){
        return this.player2;
    }

    public void setPlayer1(Player player){
        this.player1 = player;
    }

    public void setPlayer2(Player player){
        this.player2 = player;
    }

    public Board getBoard(){
        return board;
    }
}