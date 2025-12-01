package Module7.Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FinanceTrackerApp {
    private static List<Transaction> transactions = new ArrayList<>();
    public static void main(String[] args) {

        PrintMenu PM = new PrintMenu();
        addTransaction addT = new addTransaction();
        updateTransaction upT = new updateTransaction();
        FinanceTrackerApp app = new FinanceTrackerApp();

        Scanner sc = new Scanner(System.in);
        while (true) {
            PM.printMenu();
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    addT.addTransaction();
                    Transaction trans = new Transaction(addT.id,addT.type, addT.amount,addT.description, addT.date);
                    transactions.add(trans);
                    System.out.println("New Transaction Added Successfully");
                    break;
                case 2:
                    app.viewAllTransactions();
                    break;
                case 3:
                    System.out.println("-----Update Transaction-----");
                    System.out.print("Enter ID to update:");
                    String id = sc.next().trim();
                    boolean updateSuccess =false;
                    if (transactions.size() <= 0){
                        System.out.println("Invalid ID to update");
                        break;
                    }
                    for (Transaction t : transactions) {
                        if (t.getId().equalsIgnoreCase(id)){
                           upT.upTransaction(t);
                           updateSuccess = true;
                            System.out.println("Transaction Updated Successfully");
                            break;
                        }
                    }
                    if (!updateSuccess){
                        System.out.println("Invalid ID to update");
                    }
                    break;
                case 4:
                    System.out.println("----Delete Transaction-----");
                    boolean deleteSuccess =false;
                    System.out.print("Enter ID to delete:");
                    String deleteId = sc.next().trim();
                    if (transactions.size() <= 0){
                        System.out.println("Invalid ID to delete");
                        break;
                    }
                    for (Transaction t : transactions) {
                        if (t.getId().equalsIgnoreCase(deleteId)){
                            transactions.remove(t);
                            deleteSuccess =true;
                            System.out.println("Transaction Deleted Successfully");
                            break;
                        }
                    }
                    if (!deleteSuccess){
                        System.out.println("Invalid ID to delete");
                    }
                    break;
                case 5:
                    double balance = app.calculateBalance();
                    System.out.println("Total Balance (Income - Expense): " + balance);
                    break;
                case 6:
                    app.exitApp();
                    return;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
    }

    //View All Transactions
    private void viewAllTransactions() {
        System.out.println("\n--- All Transactions ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions to show.");
            return;
        }
        System.out.printf("%-12s | %-7s | %10s | %-20s | %s\n", "ID", "Type", "Amount","Description", "Date");
        System.out.println("-------------------------------------------------------------------------------");
        for (Transaction t : transactions) {
            System.out.println(t.toString());
        }
    }

    //Calculate Balance
    private double calculateBalance() {
        System.out.println("\n--- Calculate Balance ---");
        double balance = 0;
        double sumINCOME = 0;
        double sumEXPENSE = 0;
        if (transactions.isEmpty()) {
            return balance;
        }
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("INCOME")){
                sumINCOME += t.getAmount();
            }
            else {
                sumEXPENSE += t.getAmount();
            }
        }
        balance = sumINCOME - sumEXPENSE;
        return balance;
    }

    //Exit application
    private void exitApp(){
        System.out.println("\n Exiting Application.......");
        //System.exit(0);
    }
}