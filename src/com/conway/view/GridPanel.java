package com.conway.view;

import com.conway.model.Grid;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class GridPanel extends JPanel {
    private static final int DEFAULT_CELL_SIZE = 15;
    private static final Color ALIVE_COLOR = Color.BLACK;
    private static final Color DEAD_COLOR = Color.WHITE;
    private static final Color GRID_COLOR = Color.LIGHT_GRAY;

    private Grid grid;
    private int cellSize;
    private int rows;
    private int cols;
    private CellClickListener cellClickListener;
    private boolean drawAlive = true;

    public interface CellClickListener {
        void onCellClicked(int row, int col, boolean makeAlive);
    }

    public GridPanel(Grid grid) {
        this(grid, DEFAULT_CELL_SIZE);
    }

    public GridPanel(Grid grid, int cellSize) {
        this.grid = grid;
        this.cellSize = cellSize;
        this.rows = grid.getRows();
        this.cols = grid.getCols();
        int preferredWidth = cols * cellSize + 1;
        int preferredHeight = rows * cellSize + 1;
        setPreferredSize(new Dimension(preferredWidth, preferredHeight));
        setBackground(DEAD_COLOR);

        MouseAdapter mouseHandler = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int col = e.getX() / cellSize;
                int row = e.getY() / cellSize;
                if (isValidCell(row, col)) {
                    drawAlive = !grid.isAlive(row, col);
                    if (cellClickListener != null) {
                        cellClickListener.onCellClicked(row, col, drawAlive);
                    }
                    repaint();
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                int col = e.getX() / cellSize;
                int row = e.getY() / cellSize;
                if (isValidCell(row, col)) {
                    if (cellClickListener != null) {
                        cellClickListener.onCellClicked(row, col, drawAlive);
                    }
                    repaint();
                }
            }
        };

        addMouseListener(mouseHandler);
        addMouseMotionListener(mouseHandler);
    }

    public void setCellClickListener(CellClickListener listener) {
        this.cellClickListener = listener;
    }

    public void setGrid(Grid grid) {
        this.grid = grid;
        this.rows = grid.getRows();
        this.cols = grid.getCols();
    }

    private boolean isValidCell(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int x = c * cellSize;
                int y = r * cellSize;
                if (grid.isAlive(r, c)) {
                    g.setColor(ALIVE_COLOR);
                    g.fillRect(x, y, cellSize, cellSize);
                } else {
                    g.setColor(DEAD_COLOR);
                    g.fillRect(x, y, cellSize, cellSize);
                }
                g.setColor(GRID_COLOR);
                g.drawRect(x, y, cellSize, cellSize);
            }
        }
    }
}
