package com.conway.model;

public class GameEngine {

    public Grid nextGeneration(Grid current) {
        int rows = current.getRows();
        int cols = current.getCols();
        Grid next = new Grid(rows, cols);

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int neighbors = countNeighbors(current, r, c);
                boolean alive = current.isAlive(r, c);

                if (alive) {
                    next.setAlive(r, c, neighbors == 2 || neighbors == 3);
                } else {
                    next.setAlive(r, c, neighbors == 3);
                }
            }
        }

        return next;
    }

    private int countNeighbors(Grid grid, int row, int col) {
        int count = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                if (grid.isAlive(row + dr, col + dc)) {
                    count++;
                }
            }
        }
        return count;
    }
}
