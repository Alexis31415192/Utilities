package Tools;

public class ToolBox {//Useful methods

    public ToolBox(){}

    public int factorial(int n){//factorial method

        for(int i = n - 1; i > 1; i--) n *= i;

        return n;
    }

    public boolean isPrime(int n){

        double result = Math.floor(Math.pow(Math.cos(Math.PI * ((double) (factorial(n - 1) + 1) / n)), 2));//This was hard bruv

        if(n > 1 && result == 1) return true;

        else return false;

    }

    public int fibonacci(int start, int repeat) throws InterruptedException{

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
}
