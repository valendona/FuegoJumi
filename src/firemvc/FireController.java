package firemvc;

import javax.swing.*;

public class FireController {
    private final FireModel model;
    private FirePanel firePanel;
    private Timer timer;
    private boolean paused = false;

    public FireController(FireModel model, int initialSpeed) {
        this.model = model;
        initTimer(initialSpeed);
    }

    private void initTimer(int speed) {
        timer = new Timer(speed, e -> {
            model.updateFire();
            if (firePanel != null) {
                firePanel.repaint();
            }
        });
        timer.start();
    }

    public void setFirePanel(FirePanel panel) {
        this.firePanel = panel;
    }

    public void setSpeed(int speed) {
        timer.setDelay(speed);
    }

    public void setIgnition(int ignition) {
        model.setIgnitionIntensity(ignition);
    }

    public void setCooling(int cooling) {
        model.setCooling(cooling);
    }

    public void setConvection(int convection) {
        model.setConvectionShift(convection);
    }

    public void togglePause() {
        paused = !paused;
        if (paused) timer.stop();
        else timer.start();
    }

    public boolean isPaused() {
        return paused;
    }

    public void stepOnce() {
        if (paused) {
            model.updateFire();
            if (firePanel != null) {
                firePanel.repaint();
            }
        }
    }
}
