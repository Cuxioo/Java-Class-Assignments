public class BankAccount 
{   
    private final double interest = 0.035;
    private int acctNum;
    private String customerName;
    private double balance; 

    public BankAccount()
    {
        this.balance = 0.00;
        this.customerName = "";
        this.acctNum = 0;
    }

    public BankAccount(int account, String name, double initialBalance)
    {
        this.acctNum = account;
        this.customerName = name;
        this.balance = initialBalance;
    }

    public void setCustomerName(String name)
    {
        this.customerName = name;
    }

    public void setAccountNumber(int num)
    {
        this.acctNum = num;
    }

    public void depositMoney(double money)
    {
        this.balance += money;
    }

    public void withdrawMoney(double money)
    {
        if(this.balance > money)
        {
            this.balance -= money;
            System.out.println("Successfully withdrew $" + money + "!");
        }
        else
        {
            System.out.println("Cannot withdraw more money than your account balance!");
        }
    }

    public double getBalance()
    {
        return this.balance;
    }

    public void addInterest()
    {
        this.balance = (this.balance * interest) + this.balance;
    }

    @Override 
    public String toString()
    {
        return "Customer Name: " + this.customerName + ", Balance: " + this.balance;
    }

}
