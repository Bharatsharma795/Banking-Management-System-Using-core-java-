package projects.Banking_Management_System.models;

public class SavingAccount extends Account {
     private static final double INTEREST_RATE = 4.0;

    public SavingAccount(long accountNumber, boolean vipFacility) {
        super(accountNumber, vipFacility);
        this.accountType = "Saving";
    }

    @Override
    public void calculateInterest() {
        balance += (balance * INTEREST_RATE) / 100;
    }
    
}
