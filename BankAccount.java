import java.util.Scanner;
/**
 * BankAccount Class:
 * 1) Create the instance variables for balance, deposit, withdraw, interest, monthlyIntRate
 * 2) Use a no-arg contructor to initialize the variables, initialize the interest rate to 0.044 / 12, and the rest to 0
 * 3) Create a constructor for the integer balance and another constructor for the balence as a double
 * 4) Create 2 deposit methods, where users can deposit whole dollars or currency
 * 5) Similarly, create 2 widrawal methods, where users can widraw whole dollars or currency
 * 6) Calculate the monthly interest rate (depending on whether the balence is greater than 0)
 * 7) Use getBalance, getDeposit, getWithdraw, and getInterest to return the totals
 * @author Sreeja Vadlamudi, svadlamudi@student.sdccd.edu
 * @version 1.0
 * @since 11/9/2025
 */
public class BankAccount
{
    // instance variables
    
    //updated based on monthly deposits, withdraw, and interest
    private double balance;
    //tracks total amount deposited over the months
    private double deposit;
    //tracks total amount withdrawn over the months
    private double withdraw;
    //tracks total interest over the months
    private double interest;
    //monthly vs annual (APR) rate. Users provide APR
    private double monthlyIntRate;

    /**
     * Constructor for objects of class BankAccount
     * Sets the interest rate to 0.044/12 and initialize the rest to 0
     */
    public BankAccount()
    {
        // initialise instance variables
        monthlyIntRate = 0.044 / 12;
        balance = 0;
        deposit = 0;
        withdraw = 0;
        interest = 0;
    }

    /**
     * Constructor with integer balance and the interest rate.
     * @param inBalance starting balance
     * @param intRate annual interest rate set as a percentage
     */
    public BankAccount(int inBalance, double intRate) 
    {
        balance = inBalance;
        monthlyIntRate = (intRate / 100) / 12;
        deposit = 0;
        withdraw = 0;
        interest = 0;
    }
    
     /**
     * Constructor with double balance and the interest rate.
     * @param inBalance starting balance
     * @param intRate annual interest rate set as a percentage
     */
    public BankAccount(double inBalance, double intRate) 
    {
        balance = inBalance;
        monthlyIntRate = (intRate / 100) / 12;
        deposit = 0;
        withdraw = 0;
        interest = 0;
    }
    
     /** 
     * Adds the deposit amount given to the balance and tracks total deposits.
     * @param add deposit amount
     */
    public void makeDeposit(double add) 
    {
        balance += add;
        deposit += add;
    }
    public void makeDeposit(int add) 
    {
        balance += add;
        deposit += add;
    }

    /** 
     * Subtracts withdrawal amount given from balance and tracks total withdrawals.
     * @param sub withdrawal amount
     */
    public void makeWithdraw(double sub) 
    {
        balance -= sub;
        withdraw += sub;
    }
    public void makeWithdraw(int sub) 
    {
        balance -= sub;
        withdraw += sub;
    }
    
    public void calcInterest() 
    {
        if (balance > 0) {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }
    
    //getBalance
    public double getBalance() {
        return balance;
    }
    
    //getDeposit
    public double getDeposit() {
        return deposit;
    }
    
    //getWithdraw
    public double getWithdraw() {
        return withdraw;
    }
    
    //getInterest
    public double getInterest() {
        return interest;
    }
}