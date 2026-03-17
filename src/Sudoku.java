import java.util.*;

public class Sudoku {

    private List<List<Integer>> board;

    public Sudoku() {
        board = new ArrayList<>();
        generateEmptyBoard();
    }

    // Cria tabuleiro vazio
    private void generateEmptyBoard() {
        for (int i = 0; i < 9; i++) {
            List<Integer> row = new ArrayList<>(Collections.nCopies(9, 0));
            board.add(row);
        }
    }

    // Exibir tabuleiro
    public void printBoard() {
        for (List<Integer> row : board) {
            for (Integer num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    // Verifica se pode colocar número
    public boolean isValid(int row, int col, int num) {

        // Linha
        if (board.get(row).contains(num)) return false;

        // Coluna
        for (List<Integer> r : board) {
            if (r.get(col) == num) return false;
        }

        // Subgrid 3x3
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board.get(i).get(j) == num) return false;
            }
        }

        return true;
    }

    // Resolver Sudoku (Backtracking)
    public boolean solve() {

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                if (board.get(row).get(col) == 0) {

                    List<Integer> numbers = new ArrayList<>();
                    for (int i = 1; i <= 9; i++) numbers.add(i);

                    Collections.shuffle(numbers); // 🔥 usando Collections

                    for (int num : numbers) {
                        if (isValid(row, col, num)) {

                            board.get(row).set(col, num);

                            if (solve()) return true;

                            board.get(row).set(col, 0);
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    // Remove números pra criar jogo
    public void removeNumbers(int attempts) {
        Random rand = new Random();

        while (attempts > 0) {
            int row = rand.nextInt(9);
            int col = rand.nextInt(9);

            if (board.get(row).get(col) != 0) {
                board.get(row).set(col, 0);
                attempts--;
            }
        }
    }

    public List<List<Integer>> getBoard() {
        return board;
    }
}