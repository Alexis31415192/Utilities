import com.reevtek.tools.*;

void main(){//Default test file

    Box<String> box = new Box<>();

    box.setItem("This is a Demo\n");
    IO.println(box.getItem());

    MathUtils mathUtils = new MathUtils();

    Scanner scanner = new Scanner(System.in);

    IO.print("Please enter a calculator (factorial, primeNumber, Fibonacci): ");
    String calculator = scanner.nextLine();

    switch (calculator) {

        case "factorial" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(mathUtils.factorial(num));
        }

        case "primeNumber" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(mathUtils.isPrime(num));
        }

        case "Fibonacci" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(mathUtils.fibonacci(1, num));
        }

        default -> throw new RuntimeException("Unknown calculator");
    }
}