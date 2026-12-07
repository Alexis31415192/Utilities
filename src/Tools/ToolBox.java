package Tools;

public class ToolBox {//Useful methods

    public ToolBox(){}

    public long factorial(int factor){//factorial method

        for(int i = factor - 1; i > 1; i--){

            factor *= i;
        }

        return factor;
    }

    public boolean isPrime(int n){

        double result = Math.floor(Math.pow(Math.cos(Math.PI * ((factorial(n - 1) + 1) / n)), 2));//This doesn't work bruv

        if(n > 1 && result == 1) return true;

        else return false;

    }
}
