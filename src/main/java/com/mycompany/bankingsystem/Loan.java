package com.mycompany.bankingsystem;

public class Loan implements Statementable{
    private final String id;
    private final Customer borrower;
    private double remaining;
    private final double annualRate;
    private String lastMessage = "";
    
    public Loan(String id, Customer borrower, double amount){
        this(id, borrower, amount, 0.20); //default value for annualRate
    } 
    
    public Loan(String id, Customer borrower, double amount, double annualRate){
        if(id == null) {this.id = "Loan-0";}
            else {this.id = id;}
        
        if(borrower != null) {this.borrower = borrower;}
            else {this.borrower = new Customer("C0", "Default");}
        
        double validAmount = Account.money(amount);
        if (validAmount > 0) {this.remaining = validAmount;}
            else {this.remaining = 0;}
        
        if(annualRate >=0 && annualRate <=1) {this.annualRate = annualRate;}
            else{this.annualRate = 0.20;}
    }
    
    public String getLastMessage(){
        return lastMessage;
    }
    
    public boolean pay(double amount){
        double value = Account.money(amount);
        if(value <0)
        { lastMessage = "Amount must be greater than zero";
        return false;
        }
        
        if (value > remaining) 
        {   lastMessage = "Payment is more than the amount owed";
            return false;
        }
        
        remaining = remaining - value;
        lastMessage = "Paid";
        return true;
    }
    
    public void applyMonthlyInterest(){
        remaining = remaining + remaining * annualRate / 12;
    }
    
    @Override
    public String getStatement(){
        return "Loan: " + id + " | " + borrower.getName() + " | "
            + "Rate: " + (annualRate * 100) + "% per year, still owed: " + remaining;
    }
    
    @Override
    public void printStatement(){
        System.out.println(getStatement());
    }

    public String getId() {
        return id;
    }

    public Customer getBorrower() {
        return borrower;
    }

    public double getRemaining() {
        return remaining;
    }

    public double getAnnualRate() {
        return annualRate;
    }
  
}
