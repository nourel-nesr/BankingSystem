package com.mycompany.bankingsystem;


public class SavingsAccount extends Account {
    private static final double MINIMUM=500.0;
    private double annualRate;
    
    // constructors
    public SavingsAccount(String number, Customer owner, double openingBalance){
        this(number, owner, openingBalance, 0.12); // default value for annualRate
    }
    
    public SavingsAccount(String number, Customer owner, double openingBalance,  double annualRate){
        super(number, owner, openingBalance, MINIMUM);
        if (setAnnualRate(annualRate)) {} else {
            this.annualRate = 0.12;
        }
    }
    
    public boolean setAnnualRate(double rate){
        if (rate < 0 || rate > 1) {return false;}
        annualRate = rate;
        return true;}
    
    public double getAnnualRate() { return annualRate; }
    @Override
    public String getType() { return "Savings"; }
    @Override
    public double getMinimumBalance() { return MINIMUM; }
    @Override
    public double calculateInterest() { return getBalance() * annualRate/12;}
    @Override
    public double calculateMonthlyFee() { return 0; }
    @Override
    public double calculateWithdrawalFee(double amount) { return 5; }

}
