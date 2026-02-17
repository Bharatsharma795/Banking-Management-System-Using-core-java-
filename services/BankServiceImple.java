package projects.Banking_Management_System.services;

import projects.Banking_Management_System.models.Account;
import projects.Banking_Management_System.models.CurrentAccount;
import projects.Banking_Management_System.models.Customer;
import projects.Banking_Management_System.models.SavingAccount;
import projects.Banking_Management_System.utils.UtilityClasses;
import projects.Banking_Management_System.models.Transaction;


public class BankServiceImple  implements BankService  {

       @Override
    public void createAccount(Customer customer, int accountChoice, boolean vip) {

        long accNumber = UtilityClasses.generateAccountNumber();

        Account account;
        if (accountChoice == 1) {
            account = new SavingAccount(accNumber, vip);
        } else {
            account = new CurrentAccount(accNumber, vip);
        }

        customer.setAccount(account);
        System.out.println("Account created successfully!");
    }

    @Override
    public void deposit(Customer customer, double amount) {
        customer.getAccount().deposit(amount);



    }

    @Override
    public void withdraw(Customer customer, double amount) {
        customer.getAccount().withdraw(amount);
    }

   @Override
    public void showTransactionHistory(Customer customer) {

        Account account = customer.getAccount();

        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n--- Transaction History ---");
        for (Transaction t : account.getTransactions()) {
            System.out.println(
                t.getTransactionId() + " | " +
                t.getType() + " | ₹" +
                t.getAmount() + " | " +
                t.getDateTime()
            );
        }
    }

    @Override
    public void showCustomerDetails(Customer customer) {

        if (customer == null) {
            System.out.println("No customer found.");
            return;
        }

        System.out.println("\n--- CUSTOMER DETAILS ---");
        System.out.println("Customer ID   : " + customer.getCustomerId());
        System.out.println("Name          : " + customer.getName());
        System.out.println("Date of Birth : " + customer.getDob());
        System.out.println("Mobile Number : " + customer.getMobile());
        System.out.println("Address       : " + customer.getAddress());
        System.out.println("Government ID : " + customer.getGovId());
        System.out.println("VIP Facility  : " + (customer.getIsVip() ? "YES" : "NO"));

        if (customer.getAccount() != null) {
            System.out.println("Account Type  : " +
                    customer.getAccount().getClass().getSimpleName());
            System.out.println("Account No    : " +
                    customer.getAccount().getAccountNumber());
        }
    }



}

