public class Pawn extends Piece {

    private boolean isFirstMove;

    public Pawn(String color, int x, int y) {
        super(color, x, y, "images/" + color + "-pawn.png", 1, 1);
        this.isFirstMove = true;
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY, Piece[][] board) {
        int direction = color.equals("white") ? -1 : 1;
        
        // Движение напред (без вземане)
        if (startY == endY) {
            // Движение с едно поле
            if (endX == startX + direction && board[endX][endY] == null) {
                return true;
            }
            // Движение с две полета, само при първи ход
            if (isFirstMove && endX == startX + 2 * direction && board[endX][endY] == null && board[startX + direction][endY] == null) {
                return true;
            }
        }
        
        // Вземане по диагонал
        if (Math.abs(startY - endY) == 1 && endX == startX + direction && board[endX][endY] != null && !board[endX][endY].getColor().equals(this.color)) {
            return true;
        }

        return false;
    }

    // Метод, който ще се вика след първия ход
    public void setMoved() {
        this.isFirstMove = false;
    }
}