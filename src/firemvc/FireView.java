package firemvc;

import javax.swing.*;
import java.awt.*;

public class FireView extends JFrame {
    private final FireModel model;
    private final FireController controller;
    private final FirePanel firePanel;

    public FireView(FireModel model, FireController controller) {
        this.model = model;
        this.controller = controller;

        setTitle("Fuego Jumi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        int fireWidth = model.getWidth();
        int fireHeight = model.getHeight();

        firePanel = new FirePanel(model, fireWidth, fireHeight);
        controller.setFirePanel(firePanel);
        add(firePanel, BorderLayout.CENTER);

        JPanel controls = new JPanel(new GridBagLayout());
        controls.setBorder(BorderFactory.createTitledBorder("Parámetros del fuego"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Speed slider
        gbc.gridx = 0; gbc.gridy = 0;
        controls.add(new JLabel("Speed (ms):"), gbc);
        JSlider speedSlider = new JSlider(10, 100, 40);
        speedSlider.setMajorTickSpacing(30);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        gbc.gridx = 1;
        controls.add(speedSlider, gbc);

        // Ignition slider
        gbc.gridx = 0; gbc.gridy = 1;
        controls.add(new JLabel("Ignition (%):"), gbc);
        JSlider ignitionSlider = new JSlider(0, 100, model.getIgnitionIntensity());
        ignitionSlider.setMajorTickSpacing(20);
        ignitionSlider.setPaintTicks(true);
        ignitionSlider.setPaintLabels(true);
        gbc.gridx = 1;
        controls.add(ignitionSlider, gbc);

        // Cooling slider
        gbc.gridx = 0; gbc.gridy = 2;
        controls.add(new JLabel("Cooling:"), gbc);
        JSlider coolingSlider = new JSlider(0, 50, model.getCooling());
        coolingSlider.setMajorTickSpacing(10);
        coolingSlider.setPaintTicks(true);
        coolingSlider.setPaintLabels(true);
        gbc.gridx = 1;
        controls.add(coolingSlider, gbc);

        // Convection slider
        gbc.gridx = 0; gbc.gridy = 3;
        controls.add(new JLabel("Convection:"), gbc);
        JSlider convectionSlider = new JSlider(-3, 3, model.getConvectionShift());
        convectionSlider.setMajorTickSpacing(1);
        convectionSlider.setPaintTicks(true);
        convectionSlider.setPaintLabels(true);
        gbc.gridx = 1;
        controls.add(convectionSlider, gbc);

        // Buttons
        JPanel buttonsPanel = new JPanel(new FlowLayout());
        JButton pauseButton = new JButton("Pause");
        JButton stepButton = new JButton("Step");
        stepButton.setEnabled(false);
        buttonsPanel.add(pauseButton);
        buttonsPanel.add(stepButton);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        controls.add(buttonsPanel, gbc);

        add(controls, BorderLayout.SOUTH);

        // Eventos
        speedSlider.addChangeListener(e -> controller.setSpeed(speedSlider.getValue()));
        ignitionSlider.addChangeListener(e -> controller.setIgnition(ignitionSlider.getValue()));
        coolingSlider.addChangeListener(e -> controller.setCooling(coolingSlider.getValue()));
        convectionSlider.addChangeListener(e -> controller.setConvection(convectionSlider.getValue()));

        pauseButton.addActionListener(e -> {
            controller.togglePause();
            pauseButton.setText(controller.isPaused() ? "Resume" : "Pause");
            stepButton.setEnabled(controller.isPaused());
        });

        stepButton.addActionListener(e -> controller.stepOnce());

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
