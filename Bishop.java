public class Bishop extends Piece {
    public Bishop(boolean isWhite) { super(isWhite); }
    @Override public String getSymbol() { return isWhite ? "B" : "b"; }
    @Override public boolean isValidMove(int sR, int sC, int eR, int eC, Piece[][] b) { return true; }
}
