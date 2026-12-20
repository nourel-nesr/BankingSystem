package com.mycompany.bankingsystem;

public class Transfer {
    private final Account from;
    private final Account to;
    private final double amount;
    private boolean done;
    private String lastMessage ="";
    
    public Transfer(Account from, Account to, double amount){
        this.from = from;
        this.to = to;
        this.amount = Account.money(amount);
    }
    
    public String getLastMessage(){
        return lastMessage;
    }
    
    public boolean execute(){
        if(done){
            lastMessage = "This transfer was already made";
            return false;
        }
        
        if(from == null || to == null || from == to){
            lastMessage = "Choose 2 different accounts";
            return false;
        }
        
        if(amount < 0){
            lastMessage = "Amount must be greater than 0";
            return false;
        }
        
        if(!from.withdraw(amount, "transfer to " + to.getNumber())){
            lastMessage = from.getLastMessage();
            return false;
        }
             
        to.deposit(amount, "transfer from " + from.getNumber());
        done = true;
        lastMessage = "Transfer Complete";
        return true;
    }

    public Account getFrom() {
        return from;
    }

    public Account getTo() {
        return to;
    }

    public double getAmount() {
        return amount;
    }
    
}
