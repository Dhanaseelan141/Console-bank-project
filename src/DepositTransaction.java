public class DepositTransaction implements Transaction{
    private BankAccount bankAccount;
    public DepositTransaction (BankAccount bankAccount){
        this.bankAccount = bankAccount;
    }
   public void executetransaction(double amount){
        bankAccount.deposit(amount);
    }
}
