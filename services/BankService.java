package projects.Banking_Management_System.services;

import projects.Banking_Management_System.models.Customer;

public interface BankService {
    void createAccount( Customer customer,int accountChoice,boolean vip);

    void deposit(Customer customer,double amount);

    void withdraw(Customer customer, double amount);

    void showTransactionHistory(Customer customer);

    void showCustomerDetails(Customer customer);



    
    
}
