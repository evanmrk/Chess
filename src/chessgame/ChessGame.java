/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chessgame;

import java.awt.Color;
import java.awt.Graphics;
import java.util.LinkedList;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author evanmrk
 */
public class ChessGame {

    public static void main(String[] args) { 
        LinkedList<Piece> ps=new LinkedList<>();
        JFrame frame = new JFrame();
        frame.setBounds(10, 10, 512, 512);
        frame.setUndecorated(true);
        JPanel pn= new JPanel(){
            @Override
            public void paint(Graphics g){
                boolean white=true;
                for(int y= 0; y < 8; y++){
                    for (int x = 0; x < 8; x++) {
                        if (white){
                            g.setColor(Color.white.darker());
                        } else{
                            g.setColor(Color.black);
                        }
                        g.fillRect(x*64, y*64, 64, 64);
                        white =!white;
                    }
                    white = !white;
                }
            }
        };
        frame.add(pn);
        frame.setDefaultCloseOperation(3);
        frame.setVisible (true);
    }
    
}
