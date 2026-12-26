package models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import services.DiceRollService;
import services.MovementService;

public class Board {
    private Map<Position, Snake> snakes = new HashMap<>();
    private Map<Position, Ladder> ladders = new HashMap<>();
    private List<Player> players = new ArrayList<>();
    private int boardSize = 10;
    private int currentPlayer = 0;

    public Board(){
        snakeInit();
        ladderInit();
    }

    private void snakeInit() {

    // S1: 98 → 78
    Position m1 = MovementService.numToPosition(98);
    Position t1 = MovementService.numToPosition(78);
    snakes.put(m1, new Snake(m1, t1));

    // S2: 95 → 56
    Position m2 = MovementService.numToPosition(95);
    Position t2 = MovementService.numToPosition(56);
    snakes.put(m2, new Snake(m2, t2));

    // S3: 92 → 72
    Position m3 = MovementService.numToPosition(92);
    Position t3 = MovementService.numToPosition(72);
    snakes.put(m3, new Snake(m3, t3));

    // S4: 88 → 54
    Position m4 = MovementService.numToPosition(88);
    Position t4 = MovementService.numToPosition(54);
    snakes.put(m4, new Snake(m4, t4));

    // S5: 76 → 32
    Position m5 = MovementService.numToPosition(76);
    Position t5 = MovementService.numToPosition(32);
    snakes.put(m5, new Snake(m5, t5));

    // S6: 69 → 27
    Position m6 = MovementService.numToPosition(69);
    Position t6 = MovementService.numToPosition(27);
    snakes.put(m6, new Snake(m6, t6));

    // S7: 55 → 13
    Position m7 = MovementService.numToPosition(55);
    Position t7 = MovementService.numToPosition(13);
    snakes.put(m7, new Snake(m7, t7));

    // S8: 47 → 19
    Position m8 = MovementService.numToPosition(47);
    Position t8 = MovementService.numToPosition(19);
    snakes.put(m8, new Snake(m8, t8));
}


    private void ladderInit() {

        // L1: 3 → 22
        Position b1 = MovementService.numToPosition(3);
        Position t1 = MovementService.numToPosition(22);
        ladders.put(b1, new Ladder(t1, b1));

        // L2: 8 → 30
        Position b2 = MovementService.numToPosition(8);
        Position t2 = MovementService.numToPosition(30);
        ladders.put(b2, new Ladder(t2, b2));

        // L3: 15 → 44
        Position b3 = MovementService.numToPosition(15);
        Position t3 = MovementService.numToPosition(44);
        ladders.put(b3, new Ladder(t3, b3));

        // L4: 21 → 42
        Position b4 = MovementService.numToPosition(21);
        Position t4 = MovementService.numToPosition(42);
        ladders.put(b4, new Ladder(t4, b4));

        // L5: 28 → 76
        Position b5 = MovementService.numToPosition(28);
        Position t5 = MovementService.numToPosition(76);
        ladders.put(b5, new Ladder(t5, b5));

        // L6: 36 → 57
        Position b6 = MovementService.numToPosition(36);
        Position t6 = MovementService.numToPosition(57);
        ladders.put(b6, new Ladder(t6, b6));

        // L7: 50 → 67
        Position b7 = MovementService.numToPosition(50);
        Position t7 = MovementService.numToPosition(67);
        ladders.put(b7, new Ladder(t7, b7));

        // L8: 61 → 83
        Position b8 = MovementService.numToPosition(61);
        Position t8 = MovementService.numToPosition(83);
        ladders.put(b8, new Ladder(t8, b8));
    }



    public void addSnake(Snake snake){
        this.snakes.put(snake.getMouth(), snake);
    }
    
    public void addLadder(Ladder ladder){
        this.ladders.put(ladder.getBottom(), ladder);
    }

    public void addPlayer(String name){
        Character ch;
        if(players.size() == 0){
            ch = 'A';
        }
        else 
        ch = (char) ((int) players.get(players.size() - 1).getSymbol() + 1);
        Player newPlayer = new Player(name, ch);
        this.players.add(newPlayer);
    }

    public Player getCurrentPlayer(){
        return this.players.get(currentPlayer);
    }

    public boolean containsSnake(Position position){
        return this.snakes.containsKey(position);
    }

    public boolean containsLadder(Position position){
        return this.ladders.containsKey(position);
    }

    public Snake getSnake(Position position){
        return this.snakes.get(position);
    }

    public Ladder getLadder(Position position){
        return this.ladders.get(position);
    }

    public void nextPlayer(){
        currentPlayer = (currentPlayer + 1)%players.size();
    }

    public void startGame(){
        if(players.size() < 2){
            System.out.println("At least two players needed");
            return;
        }
        System.out.println("Game Started");
        playPlayer();
        System.out.println("Game Over");
    }


    public void playPlayer(){
        while(!play()){
            nextPlayer();
        }
    }

    public boolean play(){
        int outcome;
        do {
            outcome = DiceRollService.rollDice();
            printBoard(outcome);
            boolean isWin = MovementService.move(this, outcome);
            if(isWin){
                System.out.println("Player " + getCurrentPlayer().getName() + " wins");
                return true;
            }
        }while(outcome == 6);
        return false;
    }

    public void printBoard(int outcome){
        System.out.println("Player: " + getCurrentPlayer().getName());
        System.out.println("Outcome: " + outcome);
        for(int i = 1;i<=boardSize;i++){
            for(int j = 1;j<=boardSize;j++){
                Position newPosition = new Position(i, j);
                Optional<Player> player = getPlayerWithPosition(newPosition);
                System.out.print("| ");
                if(player.isPresent()){
                    System.out.print(player.get().getSymbol());
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public Optional<Player> getPlayerWithPosition(Position newPosition){
        for(Player player : players){
            if(player.getPosition().equals(newPosition)){
                return Optional.of(player);
            }
        }
        return Optional.empty();
    }
}