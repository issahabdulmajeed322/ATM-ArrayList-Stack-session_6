package session_6.eng;

import java.util.ArrayList;
import java.util.Scanner;

public class AtmSimulation {
    private static final int INITIAL_BALANCE = 1_000_000;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> transactions = new ArrayList<>();
        TransactionHistory history = new TransactionHistory();
        int balance = INITIAL_BALANCE;
        boolean running = true;

        System.out.println("===== ATM SIMULATION =====");
        System.out.println("Starting balance: " + balance);

        while (running) {
            printMenu();
            int menu = readInteger(input, "Select menu: ");

            switch (menu) {
                case 1: {
                    int amount = readPositiveAmount(input);
                    balance += amount;
                    transactions.add(amount);
                    history.addTransaction(amount);
                    System.out.println("Deposit successful.");
                    break;
                }
                case 2: {
                    int amount = readPositiveAmount(input);
                    if (amount > balance) {
                        System.out.println("Insufficient balance. Your balance is " + balance);
                    } else {
                        balance -= amount;
                        transactions.add(-amount);
                        history.addTransaction(-amount);
                        System.out.println("Withdrawal successful.");
                    }
                    break;
                }
                case 3:
                    System.out.println("Current balance: " + balance);
                    break;
                case 4:
                    System.out.println("Total deposited: " + calculateDeposits(transactions));
                    break;
                case 5:
                    System.out.println("Total withdrawn: " + calculateWithdrawals(transactions));
                    break;
                case 6:
                    showTransactions(transactions);
                    break;
                case 7:
                    if (history.hasTransactions()) {
                        int lastTransaction = history.undoLastTransaction();
                        transactions.remove(transactions.size() - 1);
                        balance -= lastTransaction;
                        System.out.println("Last transaction undone.");
                        System.out.println("Updated balance: " + balance);
                    } else {
                        System.out.println("There is no transaction to undo.");
                    }
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using the ATM.");
                    break;
                default:
                    System.out.println("Invalid menu. Please choose 0 to 7.");
            }
        }

        input.close();
    }

    private static void printMenu() {
        System.out.println("\n----- MENU -----");
        System.out.println("1. Deposit");
        System.out.println("2. Withdrawal");
        System.out.println("3. Check Balance");
        System.out.println("4. Amount Deposited");
        System.out.println("5. Amount Withdrawn");
        System.out.println("6. View Transactions");
        System.out.println("7. Undo Last Transaction");
        System.out.println("0. Exit");
    }

    private static int readInteger(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            if (input.hasNextInt()) {
                return input.nextInt();
            }
            System.out.println("Please enter a whole number.");
            input.next();
        }
    }

    private static int readPositiveAmount(Scanner input) {
        while (true) {
            int amount = readInteger(input, "Enter amount: ");
            if (amount > 0) {
                return amount;
            }
            System.out.println("Amount must be greater than zero.");
        }
    }

    private static int calculateDeposits(ArrayList<Integer> transactions) {
        int total = 0;
        for (int transaction : transactions) {
            if (transaction > 0) {
                total += transaction;
            }
        }
        return total;
    }

    private static int calculateWithdrawals(ArrayList<Integer> transactions) {
        int total = 0;
        for (int transaction : transactions) {
            if (transaction < 0) {
                total += -transaction;
            }
        }
        return total;
    }

    private static void showTransactions(ArrayList<Integer> transactions) {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("Transaction history (oldest to newest):");
        for (int i = 0; i < transactions.size(); i++) {
            int amount = transactions.get(i);
            String type = amount > 0 ? "Deposit" : "Withdrawal";
            System.out.println((i + 1) + ". " + type + ": " + Math.abs(amount));
        }
    }
}
