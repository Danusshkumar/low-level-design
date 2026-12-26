import controllers.TicTacToeSystem;

public class Main {
    public static void main(String[] args){
        TicTacToeSystem ticTacToeSystem = TicTacToeSystem.getInstance();
        ticTacToeSystem.setPlayer1("Danusshkumar");
        ticTacToeSystem.setPlayer2("User2");
        ticTacToeSystem.play(0, 0);
        ticTacToeSystem.play(1, 0);
        ticTacToeSystem.play(0, 1);
        ticTacToeSystem.play(1, 1);
        ticTacToeSystem.setPlayer1("Danusshkumar2");
        ticTacToeSystem.displayScores();
        ticTacToeSystem.printBoard();
        ticTacToeSystem.play(0, 2);
        System.out.println("Check point 1");

        ticTacToeSystem.play(0, 0);
        ticTacToeSystem.setPlayer1("Danusshkumar");
        ticTacToeSystem.setPlayer2("Danusshkumar2");
        ticTacToeSystem.play(0, 0);
        ticTacToeSystem.play(0, 0);
        ticTacToeSystem.play(1, 0);
        ticTacToeSystem.play(1, 1);
        ticTacToeSystem.play(2, 0);
        ticTacToeSystem.play(2, 2);
        System.out.println("Checkpoint 2");

    }
}