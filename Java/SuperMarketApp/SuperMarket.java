import java.util.Scanner;

public class SuperMarket {
    public static void main(String[] args) {
        InventoryService inventory = new InMemoryInventoryService();
        CommandProcessor processor = new CommandProcessor(inventory);
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to Snekha SuperMarket System ===");
        System.out.println("Available Commands:");
        System.out.println("1. INVENTORY=>id|name|quantity|price");
        System.out.println("2. SALE=>id|qty;id|qty");
        System.out.println("3. STOCK=>id");
        System.out.println("Type 'exit' to quit.");

        while (true) {
            System.out.print("\nEnter Command: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting SuperMarket System. Goodbye!");
                break;
            }
            processor.process(input);
        }
        scanner.close();
    }
}
