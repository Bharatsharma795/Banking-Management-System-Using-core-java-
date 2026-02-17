package projects.Banking_Management_System.models;

import java.util.List;
import java.util.ArrayList;

public abstract class Account  {


    protected long accountNumber ;
    protected double balance ;
    protected String accountType;
    protected boolean vipFacility;
    protected List<Transaction>transactions = new ArrayList<>();


    public Account(long accountNumber,boolean vipFacility){
        this.accountNumber = accountNumber;
        this.vipFacility = vipFacility;
        this.balance = 0;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    public void withdraw(double amount){
         if (balance >= amount) {
            balance -= amount;
            transactions.add(new Transaction("DEBIT", amount));
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public abstract void calculateInterest();

    public void deposit(double amount){
        balance += amount;
        transactions.add(new Transaction("CREDIT",amount));
    }

    
    public void displayBalance(){
        System.out.println("Your total Balance is: "+balance);

    }

    public long getAccountNumber() {

        try{
        return accountNumber;
        
        
        }catch(Exception e){
            System.out.println();
            return 0;
        }
    }

    


}


    
    

