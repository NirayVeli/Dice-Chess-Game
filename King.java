public class King extends Piece {
    
    public King(String color, int x, int y) {
        super(color, x, y, "images/" + color + "-king.png", 2, 3);
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY, Piece[][] board) {
        int dx = Math.abs(startX - endX);
        int dy = Math.abs(startY - endY);

        // Проверяваме дали ходът е на едно поле
        if (dx <= 1 && dy <= 1) {
            // Проверяваме дали крайната позиция не е заета от същата фигура
            if (board[endX][endY] != null && board[endX][endY].getColor().equals(this.color)) {
                return false;
            }
            return true;
        }
        return false;
    }
}