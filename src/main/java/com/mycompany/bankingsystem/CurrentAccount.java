package com.mycompany.bankingsystem;

public class CurrentAccount extends Account {
    private static final double MINIMUM= 100.0;
    
    //constructor
    public CurrentAccount(String number, Customer owner, double openingBalance) 
         {super(number, owner, openingBalance, MINIMUM);}
    
    @Override
    public String getType() { return "Current"; }
    @Override
    public double getMinimumBalance() { return MINIMUM; }
    @Override
    public double calculateInterest() { return 0; }

   
    @Override
    public double calculateMonthlyFee(){
        if (getBalance()<5000){return 20;}
        else{return 0;}
    }    

}