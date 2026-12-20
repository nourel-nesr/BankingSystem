package com.mycompany.bankingsystem;

import java.time.LocalDate;

public class Transaction {

    private final String type;
    private final double amount;
    private final double balanceAfter;
    private String note= "";
    private final LocalDate date = LocalDate.now();
    
     Transaction(String type, double amount, double balanceAfter){
          this.type= type;
          this.amount= amount;
          this.balanceAfter=balanceAfter;
     }
     Transaction(String type, double amount, double balanceAfter, String note){
          this.type= type;
          this.amount= amount;
          this.balanceAfter=balanceAfter;
          this.note= note;
     }

    public String getType() {return type;}
    public double getAmount() {return amount;}        
    public double getBalanceAfter() {return balanceAfter;}    
    public String getNote() {return note;}  
    public LocalDate getDate() {return date;}

    @Override
    public String toString() {
       String line = date + " " + type + " " + amount + " balance " + balanceAfter;
        if (!note.equals("")) {
        line = line + " " + note;
        }
        return line;
    }

     
}

