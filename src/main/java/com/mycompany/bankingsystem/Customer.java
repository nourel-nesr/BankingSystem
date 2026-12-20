package com.mycompany.bankingsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Customer {
    private final String id;
    private String name;
    private String phone;
    private final List<Account> accounts = new ArrayList<>();
    
    // constructors
    public Customer(String id, String name){
        this.id=id;
        this.name=name;
    }
    public Customer(String id, String name, String phone){
        if(id==null){this.id= "UNKNOWN";}
            else{this.id=id;}
        if(setName(name)){} else {
            this.name = "Unnamed";
        }
        if(setPhone(phone)){} else {
            this.phone = "";
        }  
    }
    
    public boolean setName(String name) {
        if (name == null){
            return false;
        }
        this.name=name;
        return true; }
    
    public boolean setPhone(String phone) {
        if (phone == null) {
            return false;
        }
        this.phone = phone;
        return true;
    }
    
    public boolean addAccount(Account account) {
         if (account == null || account.getOwner() != this) {
             /* this refers to the Customer object created
              getOwner refers to the the owner attribute in Account class*/
             return false;
         }
         accounts.add(account);
         return true;
    }
    public void removeAccount(Account account){
        accounts.remove(account);
    }    
    
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public List<Account> getAccounts() { return Collections.unmodifiableList(accounts); }

    @Override
    public String toString() {
        return id + " " + name + " " + 
                phone + " (" + accounts.size() + " accounts)";
    }
}
    
   
    
       
    
    


