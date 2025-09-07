package StonePaperScissor.Player;

import java.util.Scanner;

public abstract class Player {
    String name;
    Move move;

    Player(String name) {
        this.name = name;
    }

    public Move getMove() {
        return this.move;
    }

    public String getName() { return this.name; }

    void setMove(Move move) {
        this.move = move;
    }

    public abstract void makeMove(Scanner scanner);
}
