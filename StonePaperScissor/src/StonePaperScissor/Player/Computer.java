package StonePaperScissor.Player;

import java.util.Scanner;

public class Computer extends Player{

    public Computer() {
        super("Computer");
    }

    @Override
    public void makeMove(Scanner scanner) {
        System.out.println("Ok...Let me choose my move");
        int choice = (int) (Math.random() * 10) % 3 + 1;

        switch(choice) {
            case 1:
                this.setMove(Move.rock);
                System.out.println("I have chosen rock");
                break;
            case 2:
                this.setMove(Move.paper);
                System.out.println("I have chosen paper");
                break;
            case 3:
                this.setMove(Move.scissor);
                System.out.println("I have chosen scissor");
                break;
            default:
                break;
        }
    }
}
