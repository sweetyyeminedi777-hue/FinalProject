public class King extends Piece {
    public King(boolean isWhite) { super(isWhite); }
    @Override public String getSymbol() { return isWhite ? "K" : "k"; }
    @Override public boolean isValidMove(int sR, int sC, int eR, int eC, Piece[][] b) {
        return Math.max(Math.abs(sR - eR), Math.abs(sC - eC)) == 1;
    }
}
