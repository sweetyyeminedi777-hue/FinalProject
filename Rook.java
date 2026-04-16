public class Rook extends Piece {
    public Rook(boolean isWhite) { super(isWhite); }
    @Override public String getSymbol() { return isWhite ? "R" : "r"; }
    @Override public boolean isValidMove(int sR, int sC, int eR, int eC, Piece[][] b) { return true; }
}
