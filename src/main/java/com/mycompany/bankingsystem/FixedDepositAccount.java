package com.mycompany.bankingsystem;

public class FixedDepositAccount extends Account {
    
    private static final double MINIMUM= 1000;
    private final int termMonths;
    private int monthsPassed;
    
    public FixedDepositAccount(String number, Customer owner, double openingBalance) {
        this(number, owner, openingBalance, 12); 
    }
    
    public FixedDepositAccount(String number, Customer owner, double openingBalance, int termMonths) {
        super(number, owner, openingBalance, MINIMUM);
        if (termMonths > 0) {this.termMonths = termMonths;}
            else {this.termMonths=12; }   
    }
    
    public int getTermMonths() { return termMonths; }
    public int getMonthsPassed() { return monthsPassed; }
    @Override
    public String getType() { return "Fixed-Deposit"; }
    @Override
    public double getMinimumBalance() { return MINIMUM; }
    @Override
    public double calculateMonthlyFee() { return 0; }
    
    
    @Override
    public double calculateInterest() {
        if (monthsPassed < termMonths) {
            return getBalance() * 0.18 / 12; }
           else {return 0;}
    }
    
    @Override
    public double calculateWithdrawalFee(double amount) {
       if (monthsPassed < termMonths) {
           return amount * 0.02; }
          else{return 0;}
       } 
    
    @Override
    public void applyMonthEnd(){
        super.applyMonthEnd();
        if (!isClosed()){monthsPassed++;}
    }
    
    
        
    }

    


