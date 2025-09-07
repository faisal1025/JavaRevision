package StonePaperScissor.Player;

import java.util.Scanner;

public class Human extends Player {

    public Human(String name) {
        super(name);
    }

    @Override
    public void makeMove(Scanner scanner) {
        System.out.println(this.name + " choose your move: ");
        System.out.println("1) Rock");
        System.out.println("2) Paper");
        System.out.println("3) Scissor");

        int choice = scanner.nextInt();

        switch(choice) {
            case 1:
                this.setMove(Move.rock);
                System.out.println("You have chosen rock");
                break;
            case 2:
                this.setMove(Move.paper);
                System.out.println("You have chosen paper");
                break;
            case 3:
                this.setMove(Move.scissor);
                System.out.println("You have chosen scissor");
                break;
            default:
                break;
        }
    }
}
