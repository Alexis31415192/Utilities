import com.reevtek.tools.ToolBox;

void main(){//Default test file

    ToolBox toolBox = new ToolBox();

    Scanner scanner = new Scanner(System.in);

    IO.println("This is a demo!\n");
    IO.print("Please enter a calculator (factorial, primeNumber, Fibonacci): ");
    String calculator = scanner.nextLine();

    switch (calculator) {

        case "factorial" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(toolBox.factorial(num));
        }

        case "primeNumber" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(toolBox.isPrime(num));
        }

        case "Fibonacci" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(toolBox.fibonacci(1, num));
        }

        default -> throw new RuntimeException("Unknown calculator");
    }
}