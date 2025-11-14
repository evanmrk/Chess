/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.Queen to edit this template
 */
package chessgame;

/**
 *
 * @author USER
 */
public class Rook extends Piece {
    public Rook(String color, int row, int col) {
        super(color, row, col);
    }

    @Override
    public boolean isValidMove(int targetRow, int targetCol, Piece[][] board) {
        // Gerakan horizontal atau vertikal saja
        if (row != targetRow && col != targetCol) {
            return false;
        }
        
        // Cek apakah ada bidak di jalan
        if (row == targetRow) {
            int start = Math.min(col, targetCol) + 1;
            int end = Math.max(col, targetCol);
            for (int c = start; c < end; c++) {
                if (board[row][c] != null) {
                    return false;
                }
            }
        } else {
            int start = Math.min(row, targetRow) + 1;
            int end = Math.max(row, targetRow);
            for (int r = start; r < end; r++) {
                if (board[r][col] != null) {
                    return false;
                }
            }
        }
        return true;
    }
}
