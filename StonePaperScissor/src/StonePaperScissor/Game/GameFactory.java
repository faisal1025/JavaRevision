package StonePaperScissor.Game;

import java.util.Scanner;

public class GameFactory {
    int gameType;
    public GameFactory(int type) {
        this.gameType = type;
    }
    public Game createGame() {
        Scanner scanner1 = new Scanner(System.in);

        if(this.gameType == 2){
            System.out.println("Player1 enter your name: ");
            String name1 = scanner1.nextLine();
            System.out.println("Player2 enter your name: ");
            String name2 = scanner1.nextLine();
            return new Game(name1, name2);
        }else {
            System.out.println("Enter your name: ");
            String name = scanner1.nextLine();
            return new Game(name);
        }
    }
}
