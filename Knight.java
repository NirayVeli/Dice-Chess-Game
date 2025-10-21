public class Knight extends Piece {
    
    public Knight(String color, int x, int y) {
        super(color, x, y, "images/" + color + "-knight.png", 3, 1);
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY, Piece[][] board) {
        int dx = Math.abs(startX - endX);
        int dy = Math.abs(startY - endY);

        // Проверяваме дали ходът е във формата на 'L'
        if ((dx == 1 && dy == 2) || (dx == 2 && dy == 1)) {
            // Проверяваме дали крайната позиция не е заета от същата фигура
            if (board[endX][endY] != null && board[endX][endY].getColor().equals(this.color)) {
                return false;
            }
            return true;
        }
        return false;
    }
}