public class Pawn extends Piece {
    public Pawn(boolean isWhite) { super(isWhite); }
    @Override public String getSymbol() { return isWhite ? "P" : "p"; }
    @Override public boolean isValidMove(int sR, int sC, int eR, int eC, Piece[][] b) {
        int dir = isWhite ? -1 : 1;
        return (sC == eC && eR == sR + dir && b[eR][eC] == null);
    }
}
