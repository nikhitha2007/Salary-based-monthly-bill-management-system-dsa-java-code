import java.util.ArrayList;
import java.util.Scanner;

class Bill {
    String name;
    double amount;

    Bill(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }
}

public class BillManager {

    static ArrayList<Bill> bills = new ArrayList<>();
    static double salary = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Salary Based Bill Management =====");
            System.out.println("1. Enter Salary");
            System.out.println("2. Add Bill");
            System.out.println("3. View Bills");
            System.out.println("4. Show Summary");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Monthly Salary: ");
                    salary = sc.nextDouble();
                    break;

                case 2:
                    addBill(sc);
                    break;

                case 3:
                    viewBills();
                    break;

                case 4:
                    showSummary();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    public static void addBill(Scanner sc) {

        System.out.print("Enter Bill Name: ");
        String name = sc.nextLine();

        if (!name.matches("[a-zA-Z ]+")) {
            System.out.println("Bill name must contain only alphabets.");
            return;
        }

        System.out.print("Enter Bill Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        bills.add(new Bill(name, amount));

        System.out.println("Bill added successfully!");
    }

    public static void viewBills() {

        if (bills.isEmpty()) {
            System.out.println("No bills added yet.");
            return;
        }

        System.out.println("\n--- Bill List ---");

        for (Bill b : bills) {
            System.out.println(b.name + " : ₹" + b.amount);
        }
    }

    public static void showSummary() {

        double total = 0;

        for (Bill b : bills) {
            total += b.amount;
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Salary: ₹" + salary);
        System.out.println("Total Bills: ₹" + total);
        System.out.println("Remaining Balance: ₹" + (salary - total));
    }
}