import java.io.*;
import java.util.*;

public class Admin {

    private Scanner scanner;

    public Admin(Scanner scanner) {
        this.scanner = scanner;
    }

    public void adminMenu() {

        while (true) {

            System.out.println("\n========== ADMIN PANEL ==========");
            System.out.println("1. View Users");
            System.out.println("2. View Auctions");
            System.out.println("3. Logout");

            System.out.print("Choose: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException | java.util.NoSuchElementException e) {
                choice = -1;
            }

            switch (choice) {

                case 1:
                    viewUsers();
                    break;

                case 2:
                    viewAuctions();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void viewUsers() {

        System.out.println("\n--------- USERS ---------");

        try (BufferedReader br =
                     new BufferedReader(
                         new FileReader("users.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Could not read users.");
        }
    }

    private void viewAuctions() {

        System.out.println("\n--------- AUCTIONS ---------");

        try (BufferedReader br =
                     new BufferedReader(
                         new FileReader("items.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Could not read auctions.");
        }
    }
}