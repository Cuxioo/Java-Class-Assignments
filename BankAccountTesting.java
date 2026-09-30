public class BankAccountTesting 
{
    public static void main(String[] args) 
    {
        BankAccount defaultAccount = new BankAccount();
        System.out.println(defaultAccount);

        defaultAccount.setCustomerName("Alex Smith");
        defaultAccount.setAccountNumber(12345);
        defaultAccount.depositMoney(500.00);
        defaultAccount.withdrawMoney(125.50);

        System.out.println("Balance: " + defaultAccount.getBalance());
        System.out.println(defaultAccount.toString());

        BankAccount fundedAccount = new BankAccount(67890, "Jamie Lee", 1000.00);
        fundedAccount.depositMoney(250.00);
        fundedAccount.withdrawMoney(100.00);
        System.out.println(fundedAccount.getBalance());
        System.out.println(fundedAccount);

        fundedAccount.withdrawMoney(2000);
        System.out.println(fundedAccount.getBalance());
        System.out.println(defaultAccount.getBalance());
        defaultAccount.addInterest();
        System.out.println(defaultAccount.getBalance());

        Weather.weatherMethod(62);
    }
}
