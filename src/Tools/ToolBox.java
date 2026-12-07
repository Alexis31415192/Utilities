package Tools;

public class ToolBox {//Useful methods

    public ToolBox(){}

    public void factorial(int factor){

        for(int i = factor - 1; i > 1; i--){

            factor *= i;
        }
        System.out.println(factor);
    }
}
