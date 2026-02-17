package projects.Banking_Management_System.models;




 class InsufficientBalanceException extends Exception{

    public InsufficientBalanceException(String message){
        super(message);
    }
        
        
}
 class MinimumBalanceException extends Exception{

    public MinimumBalanceException(String message){
        super(message);
    }
        
        
}
 class InvalidAccountException extends Exception{

    public InvalidAccountException(String message){
        super(message);
    }
        
        
}
 class InvalidAmountException extends Exception{

    public InvalidAmountException(String message){
        super(message);
    }
        
        
}

public class CustomerException extends Exception {
 
}
