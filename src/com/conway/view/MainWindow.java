package com.conway.view;

import javax.swing.JFrame;
import java.awt.BorderLayout;

public class MainWindow extends JFrame {
    private final GridPanel gridPanel;
    private final ControlPanel controlPanel;

    public MainWindow(GridPanel gridPanel, ControlPanel controlPanel) {
        this.gridPanel = gridPanel;
        this.controlPanel = controlPanel;

        setTitle("Conway's Game of Life");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(gridPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public GridPanel getGridPanel() {
        return gridPanel;
    }

    public ControlPanel getControlPanel() {
        return controlPanel;
    }
}
