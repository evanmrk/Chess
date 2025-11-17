/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.Queen to edit this template
 */
package chessgame;

/**
 *
 * @author USER
 */
public class Bishop extends Piece {
    public Bishop(String color, int row, int col) {
        super(color, row, col);
    }

    @Override
    public boolean isValidMove(int targetRow, int targetCol, Piece[][] board) {
        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);
        
        // Gerakan diagonal saja
        if (rowDiff != colDiff) {
            return false;
        }
        
        // Cek apakah ada bidak di jalan
        int rowStep = (targetRow > row) ? 1 : -1;
        int colStep = (targetCol > col) ? 1 : -1;
        
        int currentRow = row + rowStep;
        int currentCol = col + colStep;
        
        while (currentRow != targetRow) {
            if (board[currentRow][currentCol] != null) {
                return false;
            }
            currentRow += rowStep;
            currentCol += colStep;
        }
        return true;
    }
}
