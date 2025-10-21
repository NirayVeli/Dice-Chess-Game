public class Bishop extends Piece {
    
    public Bishop(String color, int x, int y) {
        super(color, x, y, "images/" + color + "-bishop.png", 2, 2);
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY, Piece[][] board) {
        int dx = Math.abs(startX - endX);
        int dy = Math.abs(startY - endY);

        // Проверяваме дали ходът е по диагонал
        if (dx != dy) {
            return false;
        }
        
        // Проверка за фигури по пътя
        int xStep = Integer.signum(endX - startX);
        int yStep = Integer.signum(endY - startY);
        
        int x = startX + xStep;
        int y = startY + yStep;
        
        while (x != endX && y != endY) {
            if (board[x][y] != null) {
                return false; // Има фигура по пътя
            }
            x += xStep;
            y += yStep;
        }

        // Проверка дали крайната позиция е заета от фигура със същия цвят
        if (board[endX][endY] != null && board[endX][endY].getColor().equals(this.color)) {
            return false;
        }
        
        return true;
    }
}