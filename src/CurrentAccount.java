public class CurrentAccount extends BankAccount{
    private double overDraftLimit = 1000;
    public CurrentAccount(double balance){
        super(balance);
    }

    @Override
    void withdraw(double amount){
        if(amount > 0 && amount <= getBalance() + overDraftLimit){
            setBalance(getBalance()- amount);
            System.out.println("Withdrawn : " + amount + " New Balance : " + getBalance());
        } else {
            System.out.println("Your Over Draft limit is reached");
        }

    }
}
