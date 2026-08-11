import java.util.*;

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

interface Account {
    void deposit(double amount) throws InvalidAmountException;

    void withdraw(double amount) throws InvalidAmountException;
    double getBalance();
}

abstract class BaseAccount implements Account{
    protected double balance;

    public BaseAccount(double initialBalance) throws InvalidAmountException{
        validateAmount(initialBalance);
        this.balance = initialBalance;
    }

    @Override
    public void deposit(double amount) throws InvalidAmountException {
        validateAmount(amount);
        this.balance += amount;
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException {
        validateAmount(amount);
        if (amount > balance) {
            throw new InvalidAmountException("Error: Insufficient balance.");
        }
        this.balance -= amount;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    protected void validateAmount(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Error: amount cannot be negative");
        }
    }
}


class SavingsAccount extends BaseAccount {
    private final double interestRate; 

    public SavingsAccount(double initialBalance, double interestRate) throws InvalidAmountException {
        super(initialBalance);
        this.interestRate = interestRate;
    }

    public void applyInterest(){
        this.balance += this.balance * interestRate;
    }
}

public class Q8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = input.nextDouble();
        System.out.print("deposit: ");
        double dp = input.nextDouble();
        System.out.print("withdraw: ");
        double wtdr = input.nextDouble();
        try{
            SavingsAccount account = new SavingsAccount(balance, 0.05);

            try {
                account.deposit(dp);
            } 
            catch (InvalidAmountException e){
                System.out.println(e.getMessage());
            }
  
            account.applyInterest();  
           
            System.out.printf("Final Balance : %.2f%n", account.getBalance());

        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }
}