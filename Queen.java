public class Queen extends Piece {
    
    public Queen(String color, int x, int y) {
        super(color, x, y, "images/" + color + "-queen.png", 3, 2);
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY, Piece[][] board) {
        int dx = Math.abs(startX - endX);
        int dy = Math.abs(startY - endY);
        
        // Проверяваме дали е ход като на топ
        if (startX == endX || startY == endY) {
            // Логика за движение като на топ
            if (startX == endX) { // Хоризонтално
                int step = Integer.signum(endY - startY);
                for (int i = startY + step; i != endY; i += step) {
                    if (board[startX][i] != null) return false;
                }
            } else { // Вертикално
                int step = Integer.signum(endX - startX);
                for (int i = startX + step; i != endX; i += step) {
                    if (board[i][startY] != null) return false;
                }
            }
        } 
        // Проверяваме дали е ход като на офицер
        else if (dx == dy) {
            // Логика за движение като на офицер
            int xStep = Integer.signum(endX - startX);
            int yStep = Integer.signum(endY - startY);
            
            int x = startX + xStep;
            int y = startY + yStep;
            
            while (x != endX && y != endY) {
                if (board[x][y] != null) return false;
                x += xStep;
                y += yStep;
            }
        } 
        else {
            return false; // Невалиден ход
        }
        
        // Проверка на крайната позиция
        if (board[endX][endY] != null && board[endX][endY].getColor().equals(this.color)) {
            return false;
        }
        
        return true;
    }
}