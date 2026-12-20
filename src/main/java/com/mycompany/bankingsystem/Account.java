package com.mycompany.bankingsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections; //to be able to use unmodifiableList

public abstract class Account implements Statementable{
    private final String number;
    private final Customer owner;// object from Customer class
    private double balance;
    private boolean closed;
    private String lastMessage = "";
    private final List<Transaction> history = new ArrayList<>();
    
    
    public Account(String number, Customer owner, double openingBalance, double MINIMUM){
        
        if (number == null||number.equals("")){
            this.number= "ACC-0";
        }
            else {
                this.number=number;
        }
        if (owner!=null){
            this.owner=owner;
        }
            else{ // creates a placeholder that isn't registered f ay bank fa it will be refused
                this.owner= new Customer("C0", "Default", "0");
        }
        if (openingBalance<MINIMUM) {this.balance = MINIMUM;}
            else{this.balance = openingBalance;}        
        history.add(new Transaction("OPEN", this.balance, this.balance));
    }
        
    
        public abstract String getType();
        public abstract double getMinimumBalance();
        public abstract double calculateInterest();
        public abstract double calculateMonthlyFee();
        
        public double calculateWithdrawalFee(double amount){ //default, only Savings and FixedDeposit override it
        return 0;
        }
        
        public static double money(double amount){
            if (amount<=0){return -1;}
            return amount;
        }
        
        public boolean isClosed() { //getClosed
            return closed;
        }
        
        //FOR DEPOSIT
        public boolean deposit(double amount, String note) {
            if (closed){
                lastMessage= "Account " + number+ " is closed";
                return false;
            }
            double value = money(amount);
            if (value<0) {
                lastMessage = "Amount must be greater than zero.";
                return false;
            }
            balance = balance + value;
            history.add(new Transaction("DEPOSIT", value, balance, note));
            lastMessage = "Done";
            return true;
        }
        
         public boolean deposit(double amount) {
            return deposit(amount, "");
        }
         
        // FOR WITHDRAWAL
        public boolean withdraw(double amount, String note) {
            if (closed) {
                lastMessage = "Account " + number + " is closed";
                return false;
            }
            double value = money(amount);
            if (value<0) {
                lastMessage = "Amount must be greater than zero";
                return false;
            }
            double fee = calculateWithdrawalFee(value);
            if (balance - value - fee < getMinimumBalance()) {
                lastMessage = "Rejected: balance would fall below the minimum of " + getMinimumBalance();
                return false;
            }
            balance = balance - value;
            history.add(new Transaction("WITHDRAW", value, balance, note));
            if (fee>0) {
                balance = balance - fee;
                history.add(new Transaction("FEE", fee, balance, "withdrawal fee"));
            }
            lastMessage = "Done";
            return true;
        } 
         
        public boolean withdraw(double amount) {
            return withdraw(amount, "");
        }
         
        
        public void applyMonthEnd() {
            if (closed) {return;}
            double interest = Math.round(calculateInterest() * 100.0) / 100.0;
            if (interest>0) {
                balance = Math.round((balance + interest) * 100.0) / 100.0;
                history.add(new Transaction("INTEREST", interest, balance));
            }
            double fee = Math.round(calculateMonthlyFee() * 100.0) / 100.0;
            if (balance - fee <getMinimumBalance()) {
                fee = Math.round((balance - getMinimumBalance()) * 100.0) / 100.0;
            }
            if (fee>0) {
                balance = Math.round((balance - fee) * 100.0) / 100.0;
                history.add(new Transaction("FEE", fee, balance, "monthly fee"));
            }
        } 
         
        public double close() {
            if (closed) {
                lastMessage = "Account " + number + " is already closed.";
                return -1;
            }
            double fee = calculateWithdrawalFee(balance);
            if (fee>balance) {
                fee = balance;
            }
            double payout = balance - fee;
            //reset account
            balance = 0;
            closed = true;
            history.clear();
            lastMessage = "Closed.";
            return payout;
        }

    @Override
        public String getStatement() {       
            String text = getType() + " account " + number + " " + owner.getName() + "\n";
            for (Transaction t : history) {
                text = text + t.toString() + "\n";
            }
            text = text + "Current balance: " + balance + "\n";
            return text;
        }

    @Override
        public void printStatement() {
            System.out.print(getStatement());
         }
               
    public String getNumber() {return number;}       
    public Customer getOwner() {return owner;}        
    public double getBalance() {return balance;} // there is no setBalance()
    public String getLastMessage() {return lastMessage;}
    public List<Transaction> getHistory() {
        return Collections.unmodifiableList(history);
    }  
   
    @Override
    public String toString() {
        return number + " " + getType() + " " + 
                owner.getName() + " " + balance;
    }
    
    }

   
   
