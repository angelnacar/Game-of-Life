package com.conway.controller;

import com.conway.model.GameEngine;
import com.conway.model.Grid;
import com.conway.view.ControlPanel;
import com.conway.view.GridPanel;
import com.conway.view.MainWindow;

import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameController {
    private final GameEngine engine;
    private final Grid initialGrid;
    private Grid currentGrid;
    private final MainWindow view;
    private final ControlPanel controls;
    private final GridPanel gridPanel;
    private Timer timer;
    private int generation;

    public GameController(int rows, int cols) {
        engine = new GameEngine();
        initialGrid = new Grid(rows, cols);
        currentGrid = initialGrid.copy();
        gridPanel = new GridPanel(currentGrid);
        controls = new ControlPanel();
        view = new MainWindow(gridPanel, controls);
        generation = 0;

        setupListeners();
        updateStats();
    }

    private void setupListeners() {
        gridPanel.setCellClickListener((row, col, makeAlive) -> {
            currentGrid.setAlive(row, col, makeAlive);
            updateStats();
            gridPanel.repaint();
        });

        controls.setStartPauseAction(e -> toggleSimulation());
        controls.setStepAction(e -> stepSimulation());
        controls.setClearAction(e -> clearSimulation());
        controls.setResetAction(e -> resetSimulation());

        timer = new Timer(controls.getSpeed(), e -> stepSimulation());

        controls.setSpeedChangeListener(e -> {
            if (!timer.isRunning()) {
                timer.setDelay(controls.getSpeed());
            }
        });
    }

    private void toggleSimulation() {
        if (controls.isRunning()) {
            pauseSimulation();
        } else {
            startSimulation();
        }
    }

    private void startSimulation() {
        timer.setDelay(controls.getSpeed());
        timer.start();
        controls.setRunning(true);
    }

    private void pauseSimulation() {
        timer.stop();
        controls.setRunning(false);
    }

    private void stepSimulation() {
        currentGrid = engine.nextGeneration(currentGrid);
        gridPanel.setGrid(currentGrid);
        generation++;
        updateStats();
        gridPanel.repaint();
    }

    private void clearSimulation() {
        pauseSimulation();
        currentGrid.clear();
        generation = 0;
        updateStats();
        gridPanel.repaint();
    }

    private void resetSimulation() {
        pauseSimulation();
        currentGrid = initialGrid.copy();
        gridPanel.setGrid(currentGrid);
        generation = 0;
        updateStats();
        gridPanel.repaint();
    }

    private void updateStats() {
        SwingUtilities.invokeLater(() -> {
            controls.setGeneration(generation);
            controls.setPopulation(currentGrid.countAlive());
        });
    }

    public void show() {
        SwingUtilities.invokeLater(() -> view.setVisible(true));
    }
}
