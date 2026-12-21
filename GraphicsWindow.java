import javax.swing.JFrame;

/**
 * GraphicsWindow
 */
public class GraphicsWindow {

    private JFrame frame;
    private GraphicsPanel panel;

    public GraphicsWindow() {
        frame = new JFrame("Financial Graphics");

        panel = new GraphicsPanel();

        frame.add(panel);
        frame.setSize(1000, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
