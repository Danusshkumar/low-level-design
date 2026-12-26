package services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Game;
import models.Player;

public class ScoreBoard {
    private Map<Player, Integer> scores = new HashMap<>();
    private List<Game> games = new ArrayList<>();
    private static ScoreBoard scoreBoard = new ScoreBoard();

    private ScoreBoard(){
        
    }

    public void displayScores(){
        for(Map.Entry<Player, Integer> entry : scores.entrySet()){
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }

    public void updateWin(Player player){
        scores.put(player, scores.getOrDefault(player, 0) + 1);
    }

    public void addGame(Game game){
        this.games.add(game);
    }

    public static ScoreBoard getInstance(){
        return scoreBoard;
    }
}