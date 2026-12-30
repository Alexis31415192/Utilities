package com.reevtek.tools;

public class ToolBox {//Misc utilities

    private ToolBox() {}//Avoids instantiation

    public static void matrixPrinter(int rows, int columns, char symbol, String separator, String matrixType) {//Prints a cool matrix :3

        switch(matrixType) {

            case "Custom" -> IO.println(matrixGen(rows, columns, symbol, separator));

            case "Random" -> {

                int[] input = {rows, columns};

                IO.println(randMatrix(input));
            }

            default -> throw new IllegalArgumentException("Invalid argument");
        }
    }

    public static String matrixGen(int rows, int columns, char symbol, String separator) {//Generates a cool matrix :3

        StringBuilder matrix = new StringBuilder();

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                matrix.append(symbol).append(separator);
            }
            matrix.append("\n");
        }

        return matrix.toString();
    }

    public static String randMatrix(int[] sizeLim){//Generates a random matrix (Good for data training for AI, I guess)

        StringBuilder matrix = new StringBuilder();

        for (int i = 0; i < (sizeLim[0] * Math.random()); i++) {

            for (int j = 0; j < (sizeLim[1] * Math.random()); j++) {

                matrix.append((100 * Math.random()));
            }

            matrix.append("\n");
        }

        return matrix.toString();
    }

    public static String reverse(String s) {

        StringBuilder str = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {

            str.append(s.charAt(i));
        }

        return str.toString();
    }
}
