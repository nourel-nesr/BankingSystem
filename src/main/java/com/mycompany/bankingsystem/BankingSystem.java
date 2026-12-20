package com.mycompany.bankingsystem;
import java.util.Scanner;

public class BankingSystem {
    private static final Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        Bank bank = new Bank("JKNM");
        
        Customer Ali = new Customer("C1", "Ali", "01294042743");
        Customer Mona = new Customer("C2", "Mona");
        bank.addCustomer(Ali);
        bank.addCustomer(Mona);
        
        Account savings = new SavingsAccount("A1", Ali, 5000);
        Account current = new CurrentAccount("A2", Mona, 2000);
        Account fixed = new FixedDepositAccount("A3",Ali, 10000, 6);
        bank.addAccount(savings);
        bank.addAccount(current);
        bank.addAccount(fixed);
        
        runMenu(bank);
    }
    private static void runMenu(Bank bank) {
        while (true) {
            System.out.println(bank.getName());
            System.out.println("1. Add customer");
            System.out.println("2. Open account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Month end (interest and fees)");
            System.out.println("7. Print statement");
            System.out.println("8. Print all statements");
            System.out.println("9. List all");
            System.out.println("10. New loan");
            System.out.println("11. Pay loan");
            System.out.println("12. Close account");
            System.out.println("0. Exit");
            
            String choice = ask("Choice");
            if (choice.equals("1")) {
                String id = ask("New ID");
                String name = ask("Name");
                String phone = ask("Phone");
                Customer c = new Customer(id, name, phone);
                bank.addCustomer(c);
                System.out.println(bank.getLastMessage());
            } else if (choice.equals("2")) {
                openAccount(bank);
            } else if (choice.equals("3")) {
                Account a = bank.findAccount(ask("Account"));
                double amt = number("Amount");
                if (a == null) {
                    System.out.println("Account not found");
                } else if (a.deposit(amt)) {
                    System.out.println("Done. Balance: " + a.getBalance());
                } else {
                    System.out.println(a.getLastMessage());
                }
            } else if (choice.equals("4")) {
                Account a = bank.findAccount(ask("Account"));
                double amt = number("Amount");
                if (a == null) {
                    System.out.println("Account not found");
                } else if (a.withdraw(amt)) {
                    System.out.println("Done. Balance: " + a.getBalance());
                } else {
                    System.out.println(a.getLastMessage());
                }
            } else if (choice.equals("5")) {
                Account from = bank.findAccount(ask("From account"));
                Account to = bank.findAccount(ask("To account"));
                double amt = number("Amount");
                Transfer t = new Transfer(from, to, amt);
                if (t.execute()) {
                    System.out.println("Transfer complete");
                } else {
                    System.out.println(t.getLastMessage());
                }
            } else if (choice.equals("6")) {
                bank.runMonthEnd();
                System.out.println("Month end applied");
            } else if (choice.equals("7")) {
                Account a = bank.findAccount(ask("Account"));
                if (a == null) {
                    System.out.println("Account not found");
                } else {
                    a.printStatement();
                }
            } else if (choice.equals("8")) {
                for (Statementable s : bank.getStatementItems()) {
                    s.printStatement();
                }
            } else if (choice.equals("9")) {
                for (Customer c : bank.getCustomers()) {
                    System.out.println(c);
                }
                for (Account a : bank.getAllAccounts()) {
                    System.out.println(a);
                }
            } else if (choice.equals("10")) {
                String loanId = ask("Loan ID");
                Customer borrower = bank.findCustomer(ask("Customer ID"));
                double amt = number("Amount");
                if (borrower == null) {
                    System.out.println("Customer not found");
                } else {
                    Loan loan = new Loan(loanId, borrower, amt);
                    if (bank.addLoan(loan)) {
                        loan.printStatement();
                    } else {
                        System.out.println(bank.getLastMessage());
                    }
                }
            } else if (choice.equals("11")) {
                Loan loan = bank.findLoan(ask("Loan ID"));
                double amt = number("Amount");
                if (loan == null) {
                    System.out.println("Loan not found");
                } else if (loan.pay(amt)) {
                    loan.printStatement();
                } else {
                    System.out.println(loan.getLastMessage());
                }
            } else if (choice.equals("12")) {
                double payout = bank.closeAccount(ask("Account"));
                if (payout < 0) {
                    System.out.println(bank.getLastMessage());
                } else {
                    System.out.println("Closed. Paid out: " + payout);
                }
            } else if (choice.equals("0")) {
                System.out.println("Goodbye. Hope You Had Great Service");
                return;
            } else {
                System.out.println("Unknown choice.");
            }
        }
    }
    
    
    private static void openAccount(Bank bank) {
        Customer owner = bank.findCustomer(ask("Customer ID"));
        if (owner == null) {
            System.out.println("Customer not found.");
            return;
        }
        String type = ask("Type: 1 Savings, 2 Current, 3 Fixed");
        String num = ask("New account number");
        double opening = number("Opening balance");

        Account account;
        switch (type) {
            case "1":
                account = new SavingsAccount(num, owner, opening);
                break;
            case "2":
                account = new CurrentAccount(num, owner, opening);
                break;
            case "3":
                account = new FixedDepositAccount(num, owner, opening);
                break;
            default:
                System.out.println("Unknown account type.");
                return;
        }

        
        if (opening < account.getMinimumBalance()) {
            System.out.println("Opening balance must be at least " +
            account.getMinimumBalance());
            return;
        }
        if (bank.addAccount(account)) {
            System.out.println("Account opened.");
        } else {
            System.out.println(bank.getLastMessage());
        }
    }
    
    private static String ask(String label) {
        System.out.print(label + ": ");
        return in.nextLine().trim();
    }


    private static double number(String label) {
        System.out.print(label + ": ");
        return in.nextDouble();
    }
}
