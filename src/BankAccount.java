public abstract class BankAccount {
    private double balance;
    public BankAccount(double balance){
        this.balance = balance;
    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    protected void deposit(double amount){
        if(amount >0){
            balance += amount;
            System.out.println("Deposited amount " + amount + " New Balance :" + balance);
        }
    }
    abstract void withdraw(double amount);
}
