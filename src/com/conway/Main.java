package com.conway;

import com.conway.controller.GameController;

public class Main {
    public static void main(String[] args) {
        int rows = args.length > 0 ? Integer.parseInt(args[0]) : 40;
        int cols = args.length > 1 ? Integer.parseInt(args[1]) : 60;
        GameController controller = new GameController(rows, cols);
        controller.show();
    }
}
