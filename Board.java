import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board extends JPanel {
    
    private static final long serialVersionUID = 1L;
    private Piece[][] board = new Piece[8][8];
    
    private Piece selectedPiece = null;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private String currentPlayer = "white";
    
    private JPanel boardPanel;
    private JLabel statusLabel;
    
    private List<Point> validMoves = new ArrayList<>();
    
    @SuppressWarnings("unused")
	private King whiteKing;
    @SuppressWarnings("unused")
	private King blackKing;
    
    public Board() {
        setLayout(new BorderLayout());
        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(8, 8));
        statusLabel = new JLabel("На ход е: White", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Serif", Font.BOLD, 24));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        addPieces();
        drawBoard();
        add(boardPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }
    
    private void addPieces() {
        board[0][0] = new Rook("black", 0, 0);
        board[0][1] = new Knight("black", 0, 1);
        board[0][2] = new Bishop("black", 0, 2);
        board[0][3] = new Queen("black", 0, 3);
        board[0][4] = new King("black", 0, 4);
        this.blackKing = (King) board[0][4];
        board[0][5] = new Bishop("black", 0, 5);
        board[0][6] = new Knight("black", 0, 6);
        board[0][7] = new Rook("black", 0, 7);
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn("black", 1, i);
        }

        board[7][0] = new Rook("white", 7, 0);
        board[7][1] = new Knight("white", 7, 1);
        board[7][2] = new Bishop("white", 7, 2);
        board[7][3] = new Queen("white", 7, 3);
        board[7][4] = new King("white", 7, 4);
        this.whiteKing = (King) board[7][4];
        board[7][5] = new Bishop("white", 7, 5);
        board[7][6] = new Knight("white", 7, 6);
        board[7][7] = new Rook("white", 7, 7);
        for (int i = 0; i < 8; i++) {
            board[6][i] = new Pawn("white", 6, i);
        }
    }
    
    private void drawBoard() {
        boardPanel.removeAll();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JPanel square = new JPanel(new BorderLayout());
                if ((row + col) % 2 == 0) {
                    square.setBackground(new Color(240, 217, 181));
                } else {
                    square.setBackground(new Color(181, 136, 99));
                }
                for (Point p : validMoves) {
                    if (p.x == row && p.y == col) {
                        square.setBackground(new Color(100, 200, 100, 150));
                        break;
                    }
                }
                final int finalRow = row;
                final int finalCol = col;
                square.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        handleMouseClick(finalRow, finalCol);
                    }
                });
                if (board[row][col] != null) {
                    JLabel pieceLabel = new JLabel(board[row][col].getIcon());
                    square.add(pieceLabel, BorderLayout.CENTER);
                }
                boardPanel.add(square);
            }
        }
        boardPanel.revalidate();
        boardPanel.repaint();
    }
    
    private void handleMouseClick(int row, int col) {
        if (selectedPiece == null) {
            if (board[row][col] != null && board[row][col].getColor().equals(currentPlayer)) {
                selectedPiece = board[row][col];
                selectedRow = row;
                selectedCol = col;
                calculateValidMoves();
                drawBoard();
            }
        } else {
            if (isValidMove(row, col)) {
                Piece takenPiece = board[row][col];
                boolean successfulAttack = true;

                if (takenPiece != null) {
                    successfulAttack = simulateBattle(selectedPiece, takenPiece);
                }

                if (successfulAttack) {
                    if (selectedPiece instanceof Pawn) {
                        ((Pawn) selectedPiece).setMoved();
                    }

                    selectedPiece.setPosition(row, col);
                    board[row][col] = selectedPiece;
                    board[selectedRow][selectedCol] = null;
                    
                    if (takenPiece instanceof King) {
                        JOptionPane.showMessageDialog(this, currentPlayer.equals("white") ? "White wins!" : "Black wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
                        System.exit(0);
                    }
                    
                    currentPlayer = currentPlayer.equals("white") ? "black" : "white";
                    statusLabel.setText("На ход е: " + (currentPlayer.equals("white") ? "White" : "Black"));
                    
                } else {
                    JOptionPane.showMessageDialog(this, "Атаката не успя! Ходът се губи.", "Битка", JOptionPane.INFORMATION_MESSAGE);
                    currentPlayer = currentPlayer.equals("white") ? "black" : "white";
                    statusLabel.setText("На ход е: " + (currentPlayer.equals("white") ? "White" : "Black"));
                }
            } 
            
            selectedPiece = null;
            selectedRow = -1;
            selectedCol = -1;
            validMoves.clear();
            drawBoard();
        }
    }

    private boolean simulateBattle(Piece attacker, Piece defender) {
        Random rand = new Random();
        int attackScore = 0;
        int defenseScore = 0;
        
        for (int i = 0; i < attacker.getAttack(); i++) {
            attackScore += rand.nextInt(6) + 1;
        }
        
        for (int i = 0; i < defender.getDefense(); i++) {
            defenseScore += rand.nextInt(6) + 1;
        }

        String message = String.format("Битка! %s (%d) vs. %s (%d)\nРезултат: Атака %d - Защита %d",
                attacker.getClass().getSimpleName(), attacker.getAttack(),
                defender.getClass().getSimpleName(), defender.getDefense(),
                attackScore, defenseScore);

        if (attackScore > defenseScore) {
            message += "\nАтаката успя! Фигурата е взета.";
            JOptionPane.showMessageDialog(this, message, "Битка", JOptionPane.INFORMATION_MESSAGE);
            return true;
        } else {
            message += "\nАтаката не успя! Фигурата остава на място.";
            JOptionPane.showMessageDialog(this, message, "Битка", JOptionPane.INFORMATION_MESSAGE);
            return false;
        }
    }

    private void calculateValidMoves() {
        validMoves.clear();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (selectedPiece.isValidMove(selectedRow, selectedCol, row, col, board)) {
                    validMoves.add(new Point(row, col));
                }
            }
        }
    }
    
    private boolean isValidMove(int row, int col) {
        for (Point p : validMoves) {
            if (p.x == row && p.y == col) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Magic Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        Board chessBoard = new Board();
        frame.add(chessBoard);
        frame.setVisible(true);
    }
}