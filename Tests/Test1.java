import Tools.ToolBox;

void main() {

    ToolBox toolBox = new ToolBox();

    Scanner scanner = new Scanner(System.in);

    IO.println("This is a test\n");

    while (true) {

        IO.print("Enter any number: ");
        int num = scanner.nextInt();

        toolBox.factorial(num);
    }
}