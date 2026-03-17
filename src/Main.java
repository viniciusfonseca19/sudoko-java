public class Main {
    public static void main(String[] args) {

        Sudoku sudoku = new Sudoku();

        System.out.println("Gerando Sudoku...\n");

        sudoku.solve(); // gera solução completa
        sudoku.removeNumbers(40); // remove números

        sudoku.printBoard();
    }
}