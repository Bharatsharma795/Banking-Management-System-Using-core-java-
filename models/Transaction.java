package projects.Banking_Management_System.models;



import java.time.LocalDateTime;

public class Transaction  {

    private String type;
    private double amount;
    private LocalDateTime dateTime;
    private int transactionId;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    

    public int getTransactionId() {
        return transactionId;
    }



    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }



    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }


    public LocalDateTime getDateTime() {
        return dateTime;
    } 


    
}
