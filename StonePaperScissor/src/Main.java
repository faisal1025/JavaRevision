import StonePaperScissor.Game.Game;
import StonePaperScissor.Game.GameFactory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("**********************Stone Paper Scissor Begins******************");
        Scanner scanner = new Scanner(System.in);

        System.out.println("1) Me VS Computer ");
        System.out.println("2) Player1 VS Player2 ");
        System.out.println("Choose 1 or 2: ");

        int gameType = scanner.nextByte();
        Game game = new GameFactory(gameType).createGame();
        game.start();
        game.competeAndDeclare();
    }
}
