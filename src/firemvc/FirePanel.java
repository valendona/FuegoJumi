package firemvc;

import javax.swing.*;
import java.awt.*;

public class FirePanel extends JPanel {
    private final FireModel model;

    public FirePanel(FireModel model, int width, int height) {
        this.model = model;
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        model.render(g);
    }
}
