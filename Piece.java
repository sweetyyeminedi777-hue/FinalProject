public abstract class Piece {
    protected boolean isWhite;
    protected boolean hasMoved = false;

    public Piece(boolean isWhite) {
        this.isWhite = isWhite;
    }

    public boolean isWhite() { return isWhite; }
    public boolean hasMoved() { return hasMoved; }
    public void setMoved(boolean moved) { this.hasMoved = moved; }

    public abstract boolean isValidMove(int sR, int sC, int eR, int eC, Piece[][] board);
    public abstract String getSymbol();
}
