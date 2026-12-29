package com.reevtek.tools;

import java.util.Scanner;

public class ToolBox {//Misc utilities

    private ToolBox() {}//Avoids instantiation

    public static void matrixGen(int rows, int columns, char symbol, String separator) {//Generates a cool matrix :3

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                IO.print(symbol + separator);
            }
            IO.println();
        }
    }

    public static String reverse(String s) {

        String str = "";

        for (int i = s.length() - 1; i >= 0; i--) {

            str += s.charAt(i);
        }

        return str;
    }

    static void main() {

        Scanner scanner = new Scanner(System.in);

        IO.println(reverse(scanner.nextLine()));
    }
}
