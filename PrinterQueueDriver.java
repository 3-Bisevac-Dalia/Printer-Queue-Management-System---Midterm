import java.util.Scanner;

public class PrinterQueueDriver {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PrinterQueue pq = new PrinterQueue();

        int choice = 0;

        while (choice != 5) {
            printMenu();
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter document name: ");
                String name = input.nextLine();

                System.out.print("Enter number of pages: ");
                int pages = input.nextInt();

                Document doc = new Document(name, pages);
                pq.addDocument(doc);

                System.out.println("Document added.\n");

            } else if (choice == 2) {
                System.out.print("Enter document name to remove: ");
                String name = input.nextLine();

                System.out.print("Enter number of pages: ");
                int pages = input.nextInt();

                Document doc = new Document(name, pages);
                pq.removeDocument(doc);

                System.out.println("Document removed (if found).\n");

            } else if (choice == 3) {
                pq.printDocument();
                System.out.println();

            } else if (choice == 4) {
                System.out.println("Queue size: " + pq.getQueueSize() + "\n");

            } else if (choice == 5) {
                System.out.println("Exiting program.");

            } else {
                System.out.println("Invalid choice.\n");
            }
        }

        input.close();
    }

    public static void printMenu() {
        System.out.println("==== Printer Queue Menu ====");
        System.out.println("1. Add Document");
        System.out.println("2. Remove Document");
        System.out.println("3. Print Document");
        System.out.println("4. Display Queue Size");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }
}