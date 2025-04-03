public class WithdrawnTransaction implements Transaction{
    private BankAccount bankAccount;
    public WithdrawnTransaction(BankAccount bankAccount){
        this.bankAccount = bankAccount;
    }

    @Override
    public void executetransaction(double amount) {
        bankAccount.withdraw(amount);
    }
}
