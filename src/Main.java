import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static WorkspaceManager workspace = new WorkspaceManager();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = scanner.nextLine();

            if (choice.equals("2")) { // REGISTRATION
                System.out.println("\n------------------------------------------------------------");
                System.out.println("        CO-WORKER SPACE HUB     [ REGISTRATION ]");
                System.out.println("------------------------------------------------------------");
                System.out.print("Full Name: ");
                String name = scanner.nextLine();
                System.out.print("Age: ");
                int age = Integer.parseInt(scanner.nextLine());
                System.out.print("Member ID: ");
                String id = scanner.nextLine();
                System.out.print("Create a 4-digit PIN: ");
                String pin = scanner.nextLine();

                if (workspace.isMemberExists(id)) {
                    System.out.println("[!] MEMBER ALREADY EXISTS!");
                } else {
                    workspace.registerMember(name, age, id, pin);
                    System.out.println("[!] ACCOUNT CREATED SUCCESSFULLY!");
                }
                System.out.println("------------------------------------------------------------");

            } else if (choice.equals("1")) { // LOGIN
                System.out.println("\n------------------------------------------------------------");
                System.out.println("        CO-WORKER SPACE HUB [ LOGIN ]");
                System.out.println("------------------------------------------------------------");
                System.out.println("[ LOGIN ]");
                System.out.print("Member ID  : ");
                String loginID = scanner.nextLine();
                System.out.print("4-digit PIN: ");
                String loginPIN = scanner.nextLine();

                if (workspace.login(loginID, loginPIN)) {
                    System.out.println("[!] Login Successful!");
                    showManagerDashboard();
                } else {
                    System.out.println("[!] Incorrect Credentials");
                }
                System.out.println("------------------------------------------------------------");

            } else if (choice.equals("3")) {
                running = false;
                System.out.println("System shutting down...");
            }
        }
    }

    public static void displayMenu() {
        System.out.println("------------------------------------------------------------");
        System.out.println("            WELCOME TO CO-WORKER SPACE HUB                  ");
        System.out.println("------------------------------------------------------------");
        System.out.println("[1] Login (Existing Member)");
        System.out.println("[2] Register (New Member)");
        System.out.println("[3] Exit System");
        System.out.println("------------------------------------------------------------");
        System.out.print("Selection > ");
    }

    public static void showManagerDashboard() {
        boolean inManager = true;
        while (inManager) {
            System.out.println("\n====================================");
            System.out.println("      CO-WORKER SPACE MANAGER");
            System.out.println("====================================");
            System.out.println("Welcome, " + workspace.getCurrentUser().getName());
            System.out.println("1. View Available Desks/Rooms");
            System.out.println("2. Book a Space");
            System.out.println("3. Check-in/Check-out");
            System.out.println("4. View My Bookings");
            System.out.println("5. Admin Dashboard");
            System.out.println("6. Logout");
            System.out.println("------------------------------------");
            System.out.print("Selection: ");
            String choice = scanner.nextLine();
            if (choice.equals("6")) inManager = false;
            else System.out.println("Feature [" + choice + "] is under development.");
        }
    }
}