import javax.swing.ImageIcon;

public abstract class Piece {
    
    protected String color;
    protected int x;
    protected int y;
    protected ImageIcon icon;

    // Нови полета за атака и защита
    protected int attack;
    protected int defense;

    public Piece(String color, int x, int y, String iconPath, int attack, int defense) {
        this.color = color;
        this.x = x;
        this.y = y;
        this.icon = new ImageIcon(iconPath);
        this.attack = attack;
        this.defense = defense;
    }

    public abstract boolean isValidMove(int startX, int startY, int endX, int endY, Piece[][] board);

    // Нови getters за атака и защита
    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }
    
    public String getColor() {
        return color;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public ImageIcon getIcon() {
        return icon;
    }
    
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}