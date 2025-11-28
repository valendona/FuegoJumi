package firemvc;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        int fireWidth = 400;
        int fireHeight = 200;

        FireModel model = new FireModel(fireWidth, fireHeight);
        FireController controller = new FireController(model, 40);

        SwingUtilities.invokeLater(() -> {
            FireView view = new FireView(model, controller);
            view.setVisible(true);
        });
    }
}
