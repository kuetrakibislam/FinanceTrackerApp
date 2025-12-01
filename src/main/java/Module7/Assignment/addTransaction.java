package Module7.Assignment;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.UUID;

public class addTransaction {
    public String id;
    public String type;
    public double amount;
    public String date;
    public String description;
    public static final Set<String> usedIds = new HashSet<>();

    public void addTransaction() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Transaction details:");

        //id input
        while (true) {
            System.out.print("Enter ID (Leave blank to auto generate ID):");
            this.id = sc.nextLine().trim();
            if (id.isEmpty() || id == null) {
                id = UUID.randomUUID().toString().substring(0, 8);
            }
            if (usedIds.contains(id)) {
                System.out.println("Transaction already exists!");
            }
            else{
                usedIds.add(id);
                break;
            }
        }

        //type input
        while (true) {
            System.out.print("Transaction Type (INCOME / EXPENSE):");
            this.type= sc.nextLine().trim().toUpperCase();
            if (!type.equals("INCOME") && !type.equals("EXPENSE")) {
                System.out.println("Invalid transaction type");
            }
            else break;
        }

        // amount input
        while (true) {
            System.out.print("Transaction Amount:");
            this.amount = sc.nextDouble();
            if (amount <= 0) {
                System.out.println("Invalid amount");
            }
            else break;
        }

        while (true) {
            System.out.print("Transaction Date(YYYY-MM-DD):");
            this.date = sc.next().trim();
//            if (date.isEmpty()) {
//                System.out.println("Date cannot be empty");
//            }
            if (!isValidDate(this.date)) {
                System.out.println("Invalid date format");
            }
            else break;
        }

        //description input
        while (true){
            System.out.print("Transaction Description: ");
            this.description = sc.next().trim();
            if (description.isEmpty() || description == null) {
                System.out.println("Invalid description");
            }
            else break;
        }
    }

    private static boolean isValidDate(String date) {
        try{
            java.time.LocalDate.parse(date);
            return true;
        }
        catch (Exception e){
            return false;
        }

    }
}
