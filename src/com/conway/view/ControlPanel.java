package com.conway.view;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingConstants;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;

public class ControlPanel extends JPanel {
    private final JButton btnStartPause;
    private final JButton btnStep;
    private final JButton btnClear;
    private final JButton btnReset;
    private final JSlider sldSpeed;
    private final JLabel lblGeneration;
    private final JLabel lblPopulation;

    private boolean isRunning = false;

    public ControlPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

        btnStartPause = new JButton("Start");
        btnStep = new JButton("Step");
        btnClear = new JButton("Clear");
        btnReset = new JButton("Reset");

        sldSpeed = new JSlider(50, 1000, 200);
        sldSpeed.setInverted(true);
        sldSpeed.setMajorTickSpacing(250);
        sldSpeed.setPaintTicks(true);

        lblGeneration = new JLabel("Generation: 0");
        lblPopulation = new JLabel("Population: 0");

        add(btnStartPause);
        add(btnStep);
        add(btnClear);
        add(btnReset);
        add(new JLabel("Speed:"));
        add(sldSpeed);
        add(lblGeneration);
        add(lblPopulation);
    }

    public void setStartPauseAction(ActionListener listener) {
        for (ActionListener al : btnStartPause.getActionListeners()) {
            btnStartPause.removeActionListener(al);
        }
        btnStartPause.addActionListener(listener);
    }

    public void setStepAction(ActionListener listener) {
        for (ActionListener al : btnStep.getActionListeners()) {
            btnStep.removeActionListener(al);
        }
        btnStep.addActionListener(listener);
    }

    public void setClearAction(ActionListener listener) {
        for (ActionListener al : btnClear.getActionListeners()) {
            btnClear.removeActionListener(al);
        }
        btnClear.addActionListener(listener);
    }

    public void setResetAction(ActionListener listener) {
        for (ActionListener al : btnReset.getActionListeners()) {
            btnReset.removeActionListener(al);
        }
        btnReset.addActionListener(listener);
    }

    public void setSpeedChangeListener(javax.swing.event.ChangeListener listener) {
        for (javax.swing.event.ChangeListener cl : sldSpeed.getChangeListeners()) {
            sldSpeed.removeChangeListener(cl);
        }
        sldSpeed.addChangeListener(listener);
    }

    public int getSpeed() {
        return sldSpeed.getValue();
    }

    public void setRunning(boolean running) {
        this.isRunning = running;
        btnStartPause.setText(running ? "Pause" : "Start");
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setGeneration(int generation) {
        lblGeneration.setText("Generation: " + generation);
    }

    public void setPopulation(int population) {
        lblPopulation.setText("Population: " + population);
    }
}
