package com.conway.test;

import com.conway.model.GameEngine;
import com.conway.model.Grid;

public class GameEngineTest {
    public static void main(String[] args) {
        // Test 1: Blinker (period 2 oscillator)
        Grid grid = new Grid(5, 5);
        grid.setAlive(2, 1, true);
        grid.setAlive(2, 2, true);
        grid.setAlive(2, 3, true);

        GameEngine engine = new GameEngine();
        Grid gen1 = engine.nextGeneration(grid);

        boolean ok1 = gen1.isAlive(1, 2) && gen1.isAlive(2, 2) && gen1.isAlive(3, 2);
        System.out.println("Blinker test (generation 1): " + (ok1 ? "PASS" : "FAIL"));

        Grid gen2 = engine.nextGeneration(gen1);
        boolean ok2 = gen2.isAlive(2, 1) && gen2.isAlive(2, 2) && gen2.isAlive(2, 3);
        System.out.println("Blinker test (generation 2): " + (ok2 ? "PASS" : "FAIL"));

        // Test 2: Block (still life)
        Grid block = new Grid(4, 4);
        block.setAlive(1, 1, true);
        block.setAlive(1, 2, true);
        block.setAlive(2, 1, true);
        block.setAlive(2, 2, true);

        Grid blockNext = engine.nextGeneration(block);
        boolean ok3 = blockNext.isAlive(1, 1) && blockNext.isAlive(1, 2) && blockNext.isAlive(2, 1) && blockNext.isAlive(2, 2);
        System.out.println("Block still life test: " + (ok3 ? "PASS" : "FAIL"));

        if (ok1 && ok2 && ok3) {
            System.out.println("All tests passed.");
        } else {
            System.out.println("Some tests failed.");
            System.exit(1);
        }
    }
}
