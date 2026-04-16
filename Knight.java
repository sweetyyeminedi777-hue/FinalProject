public class Knight extends Piece {
    public Knight(boolean isWhite) { super(isWhite); }
    @Override public String getSymbol() { return isWhite ? "N" : "n"; }
    @Override public boolean isValidMove(int sR, int sC, int eR, int eC, Piece[][] b) { return true; }
}
