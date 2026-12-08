import Tools.ToolBox;

import java.util.Scanner;

public class Test0 {

    public static void main(String[] args) throws InterruptedException {//Default test file

        ToolBox toolBox = new ToolBox();

        Scanner scanner = new Scanner(System.in);

        IO.println("This is a demo!\n");
        System.out.print("Please enter a calculator (factorial, primeNumber, Fibonacci): ");
        String calculator = scanner.nextLine();

        switch (calculator) {

            case "factorial" -> {
                IO.print("Enter any number: ");
                int num = scanner.nextInt();

                System.out.println(toolBox.factorial(num));
            }

            case "primeNumber" -> {
                IO.print("Enter any number: ");
                int num = scanner.nextInt();

                System.out.println(toolBox.isPrime(num));
            }

            case "Fibonacci" -> {
                IO.print("Enter any number: ");
                int num = scanner.nextInt();

                System.out.println(toolBox.fibonacci(1, num));
            }

            default -> throw new RuntimeException("Unknown calculator");
        }
    }
}