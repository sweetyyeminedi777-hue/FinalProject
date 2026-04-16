import java.util.Scanner;

public class ChessGame {
    private Board board = new Board();
    private boolean whiteTurn = true;

    public void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            renderBoard();
            System.out.print((whiteTurn ? "White" : "Black") + " move (e.g. e2e4): ");
            String input = sc.nextLine();

            if (!validateInput(input)) {
                System.out.println("Invalid format! Use 'e2e4'.");
                continue;
            }

            int sC = input.charAt(0) - 'a';
            int sR = 8 - Character.getNumericValue(input.charAt(1));
            int eC = input.charAt(2) - 'a';
            int eR = 8 - Character.getNumericValue(input.charAt(3));

            if (board.move(sR, sC, eR, eC, "")) {
                whiteTurn = !whiteTurn;
            } else {
                System.out.println("Illegal Move!");
            }
        }
    }

    private boolean validateInput(String input) {
        return input.matches("[a-h][1-8][a-h][1-8]");
    }

    private void renderBoard() {
        System.out.println("\n  a b c d e f g h");
        for (int r = 0; r < 8; r++) {
            System.out.print((8 - r) + " ");
            for (int c = 0; c < 8; c++) {
                Piece p = board.getPiece(r, c);
                System.out.print((p == null ? "." : p.getSymbol()) + " ");
            }
            System.out.println(8 - r);
        }
        System.out.println("  a b c d e f g h\n");
    }

    public static void main(String[] args) {
        new ChessGame().start();
    }
}
