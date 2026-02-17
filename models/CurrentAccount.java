package projects.Banking_Management_System.models;

public class CurrentAccount extends Account {

    public CurrentAccount(long accountNumber, boolean vipFacility) {
        super(accountNumber, vipFacility);
        this.accountType = "Current";
    }

    @Override
    public void calculateInterest() {
        // No interest for current account
    }
    
}
