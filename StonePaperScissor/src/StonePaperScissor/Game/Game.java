package StonePaperScissor.Game;

import StonePaperScissor.Player.*;

import java.util.Scanner;


public class Game {
    public Player player1;
    public Player player2;
    public final Scanner scanner = new Scanner(System.in);

    public Game(String name) {
        this.player1 = new Human(name);
        this.player2 = new Computer();
    }

    public Game(String name1, String name2) {
        this.player1 = new Human(name1);
        this.player2 = new Human(name2);
    }

    public void start() {
        player1.makeMove(scanner);
        player2.makeMove(scanner);
    }

    public void competeAndDeclare() {
        if(player1.getMove().beat(player2.getMove())) {
            System.out.println(player1.getName()+" Win Successfully");
            System.out.println(player2.getName()+" Looser Looser Looser!!! :D");
        }else{
            System.out.println(player2.getName()+" Win Successfully");
            System.out.println(player1.getName()+" Looser Looser Looser!!! :D");
        }
    }
}
