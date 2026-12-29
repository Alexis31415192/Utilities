import com.reevtek.tools.*;

void main(){//MathUtils demo!

    Box<String> box = new Box<>();

    box.setItem("This is a Demo\n");
    IO.println(box.getItem());

    Scanner scanner = new Scanner(System.in);

    IO.print("Please enter a calculator (factorial, primeNumber, Fibonacci): ");
    String calculator = scanner.nextLine();

    switch (calculator) {

        case "factorial" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(MathUtils.factorial(num));
        }

        case "primeNumber" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(MathUtils.isPrime(num));
        }

        case "Fibonacci" -> {
            IO.print("Enter any number: ");
            int num = scanner.nextInt();

            IO.println(MathUtils.fibonacci(1, num));
        }

        default -> throw new RuntimeException("Unknown calculator");
    }
}