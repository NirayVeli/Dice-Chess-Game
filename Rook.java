public class Rook extends Piece {

    public Rook(String color, int x, int y) {
        super(color, x, y, "images/" + color + "-rook.png", 1, 3);
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY, Piece[][] board) {
        // Проверяваме дали ходът е по права линия
        if (startX != endX && startY != endY) {
            return false;
        }

        // Проверка за фигури по пътя
        if (startX == endX) { // Движение по хоризонтала
            int step = Integer.signum(endY - startY);
            for (int i = startY + step; i != endY; i += step) {
                if (board[startX][i] != null) {
                    return false;
                }
            }
        } else { // Движение по вертикала
            int step = Integer.signum(endX - startX);
            for (int i = startX + step; i != endX; i += step) {
                if (board[i][startY] != null) {
                    return false;
                }
            }
        }

        // Проверка дали крайната позиция е заета от фигура със същия цвят
        if (board[endX][endY] != null && board[endX][endY].getColor().equals(this.color)) {
            return false;
        }

        return true;
    }
}