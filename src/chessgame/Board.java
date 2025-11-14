package chessgame;

import javax.swing.*;
import java.awt.*;
import javax.swing.JOptionPane;


public class Board extends JPanel {
    private Piece[][] board;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private String currentPlayer = "white";
    private JFrame frame;
     
    public Board() {
        board = new Piece[8][8];
        setupBoard();
    }

    private void setupBoard() {
        // Tempatkan bidak hitam
        board[0][0] = new Rook("black", 0, 0);
        board[0][1] = new Knight("black", 0, 1);
        board[0][2] = new Bishop("black", 0, 2);
        board[0][3] = new Queen("black", 0, 3);
        board[0][4] = new King("black", 0, 4);
        board[0][5] = new Bishop("black", 0, 5);
        board[0][6] = new Knight("black", 0, 6);
        board[0][7] = new Rook("black", 0, 7);
        
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn("black", 1, i);
        }
        
        // Tempatkan bidak putih
        board[7][0] = new Rook("white", 7, 0);
        board[7][1] = new Knight("white", 7, 1);
        board[7][2] = new Bishop("white", 7, 2);
        board[7][3] = new Queen("white", 7, 3);
        board[7][4] = new King("white", 7, 4);
        board[7][5] = new Bishop("white", 7, 5);
        board[7][6] = new Knight("white", 7, 6);
        board[7][7] = new Rook("white", 7, 7);
        
        for (int i = 0; i < 8; i++) {
            board[6][i] = new Pawn("white", 6, i);
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int tileSize = 80;
        
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                // Gambar kotak
                if ((row + col) % 2 == 0) {
                    g.setColor(new Color(240, 217, 181));
                } else {
                    g.setColor(new Color(181, 136, 99));
                }
                g.fillRect(col * tileSize, row * tileSize, tileSize, tileSize);
                
                // Gambar bidak
                Piece piece = board[row][col];
                if (piece != null) {
                    g.setColor(piece.getColor().equals("white") ? Color.WHITE : Color.BLACK);
                    g.fillOval(col * tileSize + 10, row * tileSize + 10, tileSize - 20, tileSize - 20);
                    
                    g.setColor(piece.getColor().equals("white") ? Color.BLACK : Color.WHITE);
                    g.setFont(new Font("Arial", Font.BOLD, 20));
                    g.drawString(getPieceSymbol(piece), col * tileSize + 25, row * tileSize + 45);
                }
                
                // Tandai kotak yang dipilih
                if (row == selectedRow && col == selectedCol) {
                    g.setColor(Color.GREEN);
                    g.drawRect(col * tileSize, row * tileSize, tileSize, tileSize);
                }
            }
        }
    }

    private String getPieceSymbol(Piece piece) {
        if (piece instanceof King) return "K";
        if (piece instanceof Queen) return "Q";
        if (piece instanceof Rook) return "R";
        if (piece instanceof Bishop) return "B";
        if (piece instanceof Knight) return "N";
        if (piece instanceof Pawn) return "P";
        return "";
    }

    public void selectPiece(int row, int col) {
        if (board[row][col] != null && board[row][col].getColor().equals(currentPlayer)) {
            selectedRow = row;
            selectedCol = col;
            repaint();
        }
    }

    public void movePiece(int targetRow, int targetCol) {
        if (selectedRow != -1 && selectedCol != -1) {
            Piece piece = board[selectedRow][selectedCol];
            if (piece != null && piece.isValidMove(targetRow, targetCol, board)) {
                // Cek apakah target kosong atau berisi bidak lawan
                if (board[targetRow][targetCol] == null || 
                    !board[targetRow][targetCol].getColor().equals(piece.getColor())) {
                    
                    // Simpan bidak target sebelum dipindah
                    Piece capturedPiece = board[targetRow][targetCol];
                    
                    board[targetRow][targetCol] = piece;
                    board[selectedRow][selectedCol] = null;
                    piece.setPosition(targetRow, targetCol);
                    
                    // Handle promosi pawn (gunakan method dari class Pawn)
                    if (piece instanceof Pawn) {
                        Pawn pawn = (Pawn) piece;
                        if (pawn.shouldPromote()) {
                            promotePawn(targetRow, targetCol);
                        }
                    }
                    
                    //cek king idup apa nggak
                    String opponentColor = piece.getColor().equals("white")?
                            "black" : "white";
                    if (!isKingAlive(opponentColor)) {
                        showGameOver(piece.getColor());
                        return;
                    }
                
                    // Ganti giliran
                    currentPlayer = currentPlayer.equals("white") ? "black" : "white";
                }
            }
        }
        selectedRow = -1;
        selectedCol = -1;
        repaint();
    }
    
    private boolean isKingAlive(String color){
        for (int row = 0; row < 8; row++){
            for (int col = 0; col < 8; col++){
                Piece piece = board[row][col];
                if (piece instanceof King && piece.getColor().equals(color)){
                    return true;
                }
            }
        }
        return false;
    }
    
    private void promotePawn(int row, int col) {
        // Buat dialog untuk memilih bidak baru
        String[] options = {"Queen", "Rook", "Bishop", "Knight"};
        int choice = JOptionPane.showOptionDialog(
            frame, 
            "Pilih bidak untuk promosi:", 
            "Promosi Pawn", 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.QUESTION_MESSAGE, 
            null, 
            options, 
            options[0]
        );
    
        // Dapatkan warna pawn yang dipromosikan
        String color = board[row][col].getColor();
    
        // Ganti pawn dengan bidak yang dipilih
        switch (choice) {
            case 0: // Queen
                board[row][col] = new Queen(color, row, col);
                break;
            case 1: // Rook
                board[row][col] = new Rook(color, row, col);
                break;
            case 2: // Bishop
                board[row][col] = new Bishop(color, row, col);
                break;
            case 3: // Knight
                board[row][col] = new Knight(color, row, col);
                break;
            default: // Default ke Queen jika tidak ada pilihan
                board[row][col] = new Queen(color, row, col);
        }
    
        repaint(); // Perbarui tampilan
    }
    private void showGameOver(String winnerColor) {
        String winner = winnerColor.equals("white") ? "Putih" : "Hitam";
        playGameOverSound();
        
        // Tampilkan dialog game over
        int option = JOptionPane.showConfirmDialog(
            frame, 
            "Game Over! Tim " + winner + " menang!\nApakah Anda ingin bermain lagi?", 
            "Game Over", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.INFORMATION_MESSAGE
        );
        
        if (option == JOptionPane.YES_OPTION) {
            resetGame();
        } else {
            // Tutup aplikasi
            System.exit(0);
        }
    }
    
    private void resetGame() {
        // Kosongkan papan
        board = new Piece[8][8];
        
        // Reset variabel
        selectedRow = -1;
        selectedCol = -1;
        currentPlayer = "white";
    
        // Setup ulang papan
        setupBoard();
        
        // Perbarui tampilan
        repaint();
    }
    
    private void playGameOverSound() {
        Toolkit.getDefaultToolkit().beep();
    }
    
//    private void animateGameOver() {
//        Timer timer = new Timer(500, e -> {
//            // Logika animasi sederhana
//            repaint();
//        });
//        timer.start();
//    }
    
    
    
    // Getter methods yang ditambahkan
    public int getSelectedRow() {
        return selectedRow;
    }
    
    public int getSelectedCol() {
        return selectedCol;
    }
}