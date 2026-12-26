import controllers.SnakeAndLadderSystem;

public class Main {
    public static void main(String[] args) {
        SnakeAndLadderSystem snakeAndLadderSystem = SnakeAndLadderSystem.getInstance();

        snakeAndLadderSystem.addPlayer("Danusshkumar");
        snakeAndLadderSystem.addPlayer("Danusshkumar2");

        snakeAndLadderSystem.start();
    }
}