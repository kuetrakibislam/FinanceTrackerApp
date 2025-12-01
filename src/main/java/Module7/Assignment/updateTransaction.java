package Module7.Assignment;

import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Scanner;

public class updateTransaction {
    private String type;
    private double amount;
    private String date;
    private String description;

    public void upTransaction(Transaction transaction) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Current Type: " + transaction.getType());
            System.out.print("Enter Type to update/ Left blank to keep existing: ");
            type = sc.nextLine().trim().toUpperCase();
            if (type == null || type.isEmpty()||type.isBlank()) {
                type = transaction.getType();
                transaction.setType(type);
                break;
            }
            if (!type.equalsIgnoreCase("INCOME") && !type.equalsIgnoreCase("EXPENSE")) {
                System.out.println( type + "is an invalid type");
            }
            else {
                transaction.setType(type);
                break;
            }

        }

        while(true){
            System.out.println("Current Amount: " + transaction.getAmount());
            System.out.print("Enter Amount to update/ Left blank to keep existing: ");
            String value = sc.nextLine().trim();

            if (value == null || value.isEmpty()||value.isBlank()) {
                amount = transaction.getAmount();
                transaction.setAmount(amount);
                break;
            }
            if (amount <= 0) {
                System.out.println("Amount must be a positive value.");
            }
            else {
                amount = Double.parseDouble(value);
                transaction.setAmount(amount);
                break;
            }

        }

        while(true){
            System.out.println("Current Transaction Date:" + transaction.getDate());
            System.out.print("Enter Date to update/ Left blank to keep existing: " );
            date = sc.nextLine().trim();
            if (date == null || date.isEmpty()) {
                date = transaction.getDate();
                transaction.setDate(date);
                break;
            }
            try {
                java.time.LocalDate.parse(date);
                transaction.setDate(date);
                break;
            }
            catch (Exception e) {
                System.out.println("Invalid date format");
            }
        }

        while(true){
            System.out.println("Current Description: " + transaction.getDescription());
            System.out.print("Enter Description to update/ Left blank to keep existing: ");
            description = sc.nextLine().trim();
            if (description == null || description.isEmpty()) {
                description = transaction.getDescription();
                transaction.setDescription(description);
                break;
            }
            else{
                transaction.setDescription(description);
                break;
            }
        }

    }
}
