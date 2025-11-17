/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

import java.util.LinkedList;

/**
 *
 * @author evanmrk
 */
class Piece {
        int xp;
    int yp;
    boolean isWhite;
    LinkedList<Piece> ps;
    public void move(int xp, int yp, boolean isWhite, LinkedList<Piece> ps){
        this.xp = xp;
        this.yp= yp;
        this.isWhite = isWhite;
        this.ps = ps;
        ps.add(this);
    }
    
    public void move(int xp, int yp){
        ps.stream().filter((p) -> (p.xp==xp&&p.yp==yp)).forEachOrdered((p) -> {
            p.kill();
        });
        
        this.xp=xp;
        this.yp=yp;
//        for(Piece p: ps){
//            if(p.xp==xp&&p.yp==yp){
//                p.kill();
//            }
//        }
        
    }
    public void kill(){
        ps.remove(this);
    }
}
