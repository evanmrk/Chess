/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.Queen to edit this template
 */
package chessgame;

/**
 *
 * @author USER
 */
public class Pawn extends Piece {
    public Pawn(String color, int row, int col) {
        super(color, row, col);
    }

    @Override
    public boolean isValidMove(int targetRow, int targetCol, Piece[][] board) {
        int direction = color.equals("white") ? -1 : 1;
        int startRow = color.equals("white") ? 6 : 1;
        
        // Gerakan maju 1 kotak
        if (targetCol == col && targetRow == row + direction && board[targetRow][targetCol] == null) {
            return true;
        }
        
        // Gerakan maju 2 kotak dari posisi awal
        if (targetCol == col && row == startRow && targetRow == row + 2 * direction && 
            board[row + direction][col] == null && board[targetRow][targetCol] == null) {
            return true;
        }
        
        // Menangkap bidak lawan secara diagonal
        if (Math.abs(targetCol - col) == 1 && targetRow == row + direction && 
            board[targetRow][targetCol] != null && !board[targetRow][targetCol].getColor().equals(color)) {
            return true;
        }
        
        return false;
    }
    
    public boolean shouldPromote() {
        // Pawn putih mencapai baris 0, pawn hitam mencapai baris 7
        if (color.equals("white") && row == 0) {
            return true;
        } else if (color.equals("black") && row == 7) {
            return true;
        }
        return false;
    }
}
