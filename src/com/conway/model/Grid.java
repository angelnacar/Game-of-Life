package com.conway.model;

public class Grid {
    private final int rows;
    private final int cols;
    private boolean[][] cells;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new boolean[rows][cols];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public boolean isAlive(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return false;
        }
        return cells[row][col];
    }

    public void setAlive(int row, int col, boolean alive) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            cells[row][col] = alive;
        }
    }

    public void toggleCell(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            cells[row][col] = !cells[row][col];
        }
    }

    public void clear() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = false;
            }
        }
    }

    public int countAlive() {
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (cells[r][c]) count++;
            }
        }
        return count;
    }

    public Grid copy() {
        Grid copy = new Grid(rows, cols);
        for (int r = 0; r < rows; r++) {
            System.arraycopy(cells[r], 0, copy.cells[r], 0, cols);
        }
        return copy;
    }
}
