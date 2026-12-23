import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DigitalWallet[] items = new DigitalWallet[3];
        items[0] = new DigitalWallet();
        items[0].setUsername("Sample A");
        items[1] = new DigitalWallet("Sample B", 8000, 3000);
        items[2] = new DigitalWallet("Sample C", 8000,3000);

        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }

        int choice = -1;

        do {
            System.out.println("\n1. Display all objects");
            System.out.println("2. topUp");
            System.out.println("3. makePayment");
            System.out.println("4. Check balance");
            System.out.println("5. Change paymentLimit");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();

            if (choice == 1) {
                for (DigitalWallet item : items) {
                    System.out.println(item);
                }
            } else if (choice >= 2 && choice <= 5) {
                System.out.print("ID: ");
                if (!scanner.hasNextInt()) {
                    scanner.next();
                    continue;
                }
                int searchId = scanner.nextInt();

                DigitalWallet selected = null;
                for (DigitalWallet item : items) {
                    if (item.getWalletId() == searchId) {
                        selected = item;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("Object not found");
                    continue;
                }

                if (choice == 2) {System.out.print("Amount: ");
                    if (scanner.hasNextDouble()) {
                        System.out.println(selected.topUp(scanner.nextDouble()) ? "Accepted" : "Rejected");
                    } else {
                        scanner.next();
                    }
                } else if (choice == 3) {
                    System.out.print("Amount: ");
                    if (scanner.hasNextDouble()) {
                        System.out.println(selected.makePayment(scanner.nextDouble()) ? "Accepted" : "Rejected");
                    } else {
                        scanner.next();
                    }
                } else if (choice == 4) {
                    System.out.println("Balance: " + selected.getBalance());
                } else if (choice == 5) {
                    System.out.print("New limit: ");
                    if (scanner.hasNextDouble()) {
                        selected.setPaymentLimit(scanner.nextDouble());
                    } else {
                        scanner.next();
                    }
                }
            }
        } while (choice != 0);
    }
}