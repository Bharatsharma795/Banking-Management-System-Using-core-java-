package projects.Banking_Management_System.utils;

import java.util.Random;

public class UtilityClasses {

    private static long accountNum = 1000000;
     static int customerId = 212345;


     static int transictionId = 0;

    public static long generateAccountNumber(){

        return ++accountNum;
    }

    
              
    public static int generateCustomerId(){
        return new Random().nextInt(100000);
        
    }

    public static int generateTransactionId(){
        return new Random().nextInt(100000);
        
    }

}
