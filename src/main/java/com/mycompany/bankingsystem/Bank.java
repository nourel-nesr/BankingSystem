package com.mycompany.bankingsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
public class Bank {
    private final String name;
    private final List<Customer> customers = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();
    private String lastMessage = "";
    
    public Bank(String name){
        if(name == null) { this.name = "Bank";}
            else{ this.name = name;}
    }

    public String getLastMessage() {
        return lastMessage;
    }
    
    public boolean addCustomer(Customer customer){
        if(customer == null){
            lastMessage = "Invalid Customer";
            return false;
        }
        
        if(findCustomer(customer.getId()) != null){
            lastMessage = "Customer ID already exists";
            return false;
        }
        
        customers.add(customer);
        lastMessage = "Customer Added";
        return true;
    }
       
    public Customer findCustomer(String id){
        if(id == null){
            return null;
        }
        for(Customer c : customers){
            if(c.getId().equals(id)){
                return c;
            }
        }
        return null;
    }
    
    public boolean addAccount(Account account){
        if(account == null){
            lastMessage = "Invalid Account";
            return false;
        }
        
        if (findAccount(account.getNumber()) != null) {
            lastMessage = "Account number already exists";
            return false;
        }
        
        if(findCustomer(account.getOwner().getId()) == null){
            lastMessage = "Account owner is not registered in the bank";
            return false;
        }
        
        account.getOwner().addAccount(account);
        lastMessage = "Account opened";
        return true;
    }
    
    public Account findAccount(String number){
        if(number == null){
            return null;
        }
        for(Account a : getAllAccounts()){
            if(a.getNumber().equals(number)){
                return a;
            }
        }
        return null;
    }
    
    public double closeAccount(String number){
        Account account = findAccount(number);
        if(account == null){
            lastMessage = "No account with number " + number;
            return -1;
        }
        
        double payout = account.close();
        if(payout<0){
            lastMessage = account.getLastMessage();
            return -1;
        }

        account.getOwner().removeAccount(account);
        lastMessage = "Closed";
        return payout;
    }
    
    public List<Account> getAllAccounts(){
        List<Account> all = new ArrayList<>();
        for(Customer c : customers){
            all.addAll(c.getAccounts());
        }
        return all;
    }
    
    public boolean addLoan(Loan loan){
        if(loan == null){
            lastMessage = "Invalid loan";
            return false;
        }
        
        if (loan.getRemaining() <= 0) {
            lastMessage = "Loan amount must be greater than zero";
            return false;
        }
        
        if(findCustomer(loan.getBorrower().getId()) == null){
            lastMessage = "Borrower is not registered in the bank";
            return false;
        }
        if(findLoan(loan.getId()) != null){
            lastMessage = "Loan ID already exists";
            return false;
        }
        loans.add(loan);
        lastMessage = "Loan Added";
        return true;
    }
    
    public Loan findLoan(String id){
        if(id==null){
            return null;
        }
        for(Loan l : loans) {
            if(l.getId().equals(id)){
                return l;
            }
        }
        return null;
    }
    
    public void runMonthEnd(){
        for(Account a : getAllAccounts()){
            a.applyMonthEnd();
        }
        for(Loan l : loans){
            l.applyMonthlyInterest();
        }
    }
    
    public List<Statementable> getStatementItems(){
        List<Statementable> items = new ArrayList<>(getAllAccounts());
        items.addAll(loans);
        return items;
    }
    
    public String getName() { return name; }
    public List<Customer> getCustomers() {return Collections.unmodifiableList(customers); }    
}
