import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

/**
 * GraphicsPanel
 */
public class GraphicsPanel extends JPanel {

    DrawableObject rectangle;

    public GraphicsPanel() {
        setBackground(Color.WHITE);

        rectangle = new DrawableObject(20, 25, 50, 80, Color.PINK);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(Color.BLUE);
        g2.fillRect(100, 100, 200, 100);

        g2.setColor(Color.RED);
        g2.fillOval(400, 100, 100, 100);

        g2.setColor(Color.BLACK);
        g2.drawLine(100, 300, 700, 300);

        g2.setColor(rectangle.getColor());
        g2.fillRect(rectangle.getX(), rectangle.getY(), rectangle.getWidth(), rectangle.getHeight());
        
        g2.setColor(Color.BLACK);
        g2.drawString("My Financial Graphics Engine", 100, 400);
    }

}

class DrawableObject {
    private int x, y;
    private int width, height;
    private Color col;

    public DrawableObject(int x, int y, int w, int h, Color c) {
        this.x = x;
        this.y = y;
        this.width = w;
        this.height = h;
        this.col = c;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Color getColor() {
        return col;
    }
}