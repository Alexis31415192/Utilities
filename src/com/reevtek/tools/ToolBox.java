package com.reevtek.tools;

public class ToolBox {

    public static void matrixGen(int rows, int columns, char symbol, String separator){

        for(int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                System.out.print(symbol + separator);
            }
            System.out.println();
        }
    }
}
