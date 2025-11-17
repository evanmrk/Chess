/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.Queen to edit this template
 */
package chessgame;

/**
 *
 * @author USER
 */
public class Queen extends Piece {
    public Queen(String color, int row, int col) {
        super(color, row, col);
    }

    @Override
    public boolean isValidMove(int targetRow, int targetCol, Piece[][] board) {
        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);
        
        // Gerakan diagonal, horizontal, atau vertikal
        if (rowDiff == colDiff || row == targetRow || col == targetCol) {
            // Cek apakah ada bidak di jalan
            return isPathClear(targetRow, targetCol, board);
        }
        return false;
    }

    private boolean isPathClear(int targetRow, int targetCol, Piece[][] board) {
        int rowStep = (targetRow > row) ? 1 : ((targetRow < row) ? -1 : 0);
        int colStep = (targetCol > col) ? 1 : ((targetCol < col) ? -1 : 0);
        
        int currentRow = row + rowStep;
        int currentCol = col + colStep;
        
        while (currentRow != targetRow || currentCol != targetCol) {
            if (board[currentRow][currentCol] != null) {
                return false;
            }
            currentRow += rowStep;
            currentCol += colStep;
        }
        return true;
    }
}
