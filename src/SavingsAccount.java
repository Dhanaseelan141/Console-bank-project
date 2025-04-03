public class SavingsAccount extends BankAccount{
    private double interestRate = 0.04;

    public SavingsAccount(double balance){
        super(balance);
    }
    @Override
    void withdraw(double amount){
        if(amount > 0 && amount <= getBalance()){
            setBalance(getBalance()- amount);
            System.out.println("Withdrawn : " + amount + " New Balance : " + getBalance());
        } else {
            System.out.println("Insufficient balance");
        }
    }
    public void addInterest(){
        double interest =getBalance() * interestRate;
        deposit(interest);
        System.out.println("Interest deposited in bank account " + interest );
    }


}
