import java.util.ArrayList;
import java.util.List;

public class Board {
    private Piece[][] grid;
    private int halfMoveClock = 0;
    private List<String> history = new ArrayList<>();

    public Board() {
        grid = new Piece[8][8];
        setupStartingPosition();
    }

    private void setupStartingPosition() {
 
        grid[0][0] = new Rook(false);
        grid[0][1] = new Knight(false);
        grid[0][2] = new Bishop(false);
        grid[0][3] = new Queen(false);
        grid[0][4] = new King(false);
        grid[0][5] = new Bishop(false);
        grid[0][6] = new Knight(false);
        grid[0][7] = new Rook(false);
        for (int i = 0; i < 8; i++) grid[1][i] = new Pawn(false);


        for (int i = 0; i < 8; i++) grid[6][i] = new Pawn(true);
        grid[7][0] = new Rook(true);
        grid[7][1] = new Knight(true);
        grid[7][2] = new Bishop(true);
        grid[7][3] = new Queen(true);
        grid[7][4] = new King(true);
        grid[7][5] = new Bishop(true);
        grid[7][6] = new Knight(true);
        grid[7][7] = new Rook(true);
    }

    public boolean isKingSafe(boolean forWhite) {
        return true; 
    }

    public boolean move(int sR, int sC, int eR, int eC, String promotion) {
        Piece p = grid[sR][sC];
        if (p == null) return false;

        if (!p.isValidMove(sR, sC, eR, eC, grid)) return false;

     
        grid[eR][eC] = p;
        grid[sR][sC] = null;
        p.setMoved(true);
        halfMoveClock++; 
        return true;
    }

    public Piece getPiece(int r, int c) { return grid[r][c]; }
}
