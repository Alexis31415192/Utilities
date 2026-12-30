package com.reevtek.tools;

public class ToolBox {//Misc utilities

    private ToolBox() {}//Avoids instantiation

    public static void matrixPrinter(int rows, int columns, char symbol, String separator) {//Generates a cool matrix :3

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                IO.print(symbol + separator);
            }
            IO.println();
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

    public static String reverse(String s) {

        StringBuilder str = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {

            str.append(s.charAt(i));
        }

        return str.toString();
    }
}
