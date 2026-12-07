import Tools.ToolBox;

void main() {//Default test file

    ToolBox toolBox = new ToolBox();

    Scanner scanner = new Scanner(System.in);

    IO.println("This is a test\n");

    while (true) {

        IO.print("Enter any number: ");
        int num = scanner.nextInt();

        IO.println(toolBox.isPrime(num));
    }
}