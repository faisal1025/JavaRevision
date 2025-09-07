package StonePaperScissor.Player;

public enum Move {
    rock,
    paper,
    scissor;

    public boolean beat(Move other) {
        return (this == rock && other == scissor)
                || (this == scissor && other == paper)
                || (this == paper && other == rock);
    }
}
