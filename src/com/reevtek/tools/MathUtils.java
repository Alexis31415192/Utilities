package com.reevtek.tools;

public class MathUtils {//Useful math method collection

    private MathUtils(){}//Avoids instantiation

    public static int factorial(int n){//factorial method

        for(int i = n - 1; i > 1; i--) n *= i;

        return n;
    }

    public static boolean isPrime(int n){

        double result = Math.floor(Math.pow(Math.cos(Math.PI * ((double) (factorial(n - 1) + 1) / n)), 2));//This was hard bruv

        if(n > 1 && result == 1) return true;

        else return false;

    }

    public static int fibonacci(int start, int repeat) {//Fibonacci calculator

        int prev = 0;
        int curr = start;
        int next;

        for(int i = 1; i < repeat; i++){

            next = curr + prev;
            prev = curr;
            curr = next;
        }

        return curr;
    }

    public static double average(int ... inputs){//Averager

        int sum = 0;

        for(int input : inputs){

            sum += input;
        }

        return (double) sum / inputs.length;
    }
}
