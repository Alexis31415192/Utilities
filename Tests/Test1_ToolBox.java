import com.reevtek.tools.ToolBox;

void main() {

    Scanner scanner = new Scanner(System.in);

    while(true){

        IO.println("Enter rows and columns");
        int rows = scanner.nextInt();
        int columns = scanner.nextInt();
        IO.println(rows + "-" + columns);

        IO.print("Enter symbol: ");;
        char symbol = scanner.next().charAt(0);
        IO.println(symbol);

        scanner.nextLine();

        IO.print("Add separator? (Y/N/S): ");
        String separate = scanner.nextLine();

        switch(separate){

            case "Y" -> {IO.print("Add separator: ");
                         String separator = scanner.nextLine();

                         ToolBox.matrixPrinter(rows, columns, symbol, separator, "Custom");
            }

            case "N" -> ToolBox.matrixPrinter(rows, columns, symbol, "", "Custom");

            case "S" -> ToolBox.matrixPrinter(rows, columns, symbol, " ", "Custom");
        }
    }
}