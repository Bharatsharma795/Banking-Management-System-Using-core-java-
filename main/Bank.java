package projects.Banking_Management_System.main;

import java.io.IOException;
import java.util.Scanner;

import projects.Banking_Management_System.models.Customer;
import projects.Banking_Management_System.services.BankServiceImple;
import projects.Banking_Management_System.services.BankService;
import projects.Banking_Management_System.utils.UtilityClasses;

public class Bank {

public static void main(String[] args) throws NumberFormatException, IOException {

        Scanner sc = new Scanner(System.in);
        BankService bankService =  new BankServiceImple();
        Customer customer = null;

        boolean exit = false;

        while (!exit) {

             System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Customer Details");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {

                case 1:
                    System.out.println("\n--- Create Account ---");

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Date of Birth: ");
                    String dob = sc.nextLine();

                    System.out.print("Enter Mobile Number: ");
                    long mobile = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter Government ID: ");
                    String govId = sc.nextLine();

                    int customerId = UtilityClasses.generateCustomerId();
                    customer = new Customer(customerId, name, dob, mobile, address, govId);

                    System.out.println("Choose Account Type:");
                    System.out.println("1. Saving Account");
                    System.out.println("2. Current Account");
                    int accChoice = sc.nextInt();

                    System.out.println("VIP Facility?");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    int vipChoice = sc.nextInt();

                    boolean vip = (vipChoice == 1);

                    bankService.createAccount(customer, accChoice, vip);
                    break;

                case 2:
                    if (customer == null || customer.getAccount() == null) {
                        System.out.println("Please create an account first.");
                        break;
                    }

                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    bankService.deposit(customer, depositAmount);
                    System.out.println("Deposit successful!");
                    break;

                case 3:
                    if (customer == null || customer.getAccount() == null) {
                        System.out.println("Please create an account first.");
                        break;
                    }

                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    bankService.withdraw(customer, withdrawAmount);
                    break;

                case 4:
                    if (customer == null || customer.getAccount() == null) {
                        System.out.println("Please create an account first.");
                        break;
                    }

                    System.out.println("Current Balance: ₹" +
                            customer.getAccount().getBalance());
                    break;

                case 5:
                    if (customer == null) {
                        System.out.println("Please create an account first.");
                        break;
                    }
                    bankService.showCustomerDetails(customer);
                    break;

                case 6:
                    if (customer == null || customer.getAccount() == null) {
                        System.out.println("Please create an account first.");
                        break;
                    }
                    bankService.showTransactionHistory(customer);
                    break;

                case 7:
                    exit = true;
                    System.out.println("Thank you for using Bank Management System!");
                    break;


                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
    

    

