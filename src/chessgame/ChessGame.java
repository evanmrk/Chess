/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package chessgame;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
/**
 *
 * @author USER
 */

public class ChessGame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Chess Game");
        Board board = new Board();
        frame.add(board);
        frame.setSize(655, 675);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
        
    

        board.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int col = e.getX() / 80;
                int row = e.getY() / 80;
                
                if (row >= 0 && row < 8 && col >= 0 && col < 8) {
                    if (board.getSelectedRow() == -1) {
                        board.selectPiece(row, col);
                    } else {
                        board.movePiece(row, col);
                    }
                }
            }
        });
    }
}
