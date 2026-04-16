public class Queen extends Piece {
    public Queen(boolean isWhite) { super(isWhite); }
    @Override public String getSymbol() { return isWhite ? "Q" : "q"; }
    @Override public boolean isValidMove(int sR, int sC, int eR, int eC, Piece[][] b) { return true; } 
}
