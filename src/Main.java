import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Object Creation
        Scanner scanner = new Scanner(System.in);
        BankAccount account = null;


        System.out.println("\t\t\t Welcome to Dhanaseelan Bank");
        System.out.println("\t\t\t ***************************");

        System.out.print("Types pf bank Account (saving or current) : ");
        String accountType = scanner.nextLine();
        System.out.println();
        if(accountType.equalsIgnoreCase("saving")){
            account = new SavingsAccount(1000);
            System.out.println("Saving account created successfull and available balance " + account.getBalance());
        } else if(accountType.equalsIgnoreCase("current")){
            account = new CurrentAccount(1000);
            System.out.println("Current account created successfull and available balance " + account.getBalance());
        } else{
            System.out.println("Invalid account type");
        }

        Transaction depositTransaction = new DepositTransaction(account);
        Transaction withdrawTransaction = new WithdrawnTransaction(account);

        while(true){
            if(account == null){
               break;
            }
            System.out.printf("%-12s |%-12s |%-12s |%-12s","Transaction type : " , "deposit" , "withdraw" , "balance");
            String userDecision = scanner.nextLine();
            switch(userDecision){
                case "deposit" :
                    System.out.print("Enter the deposit Amount : ");
                    double depositAmount = scanner.nextDouble();
                    depositTransaction.executetransaction(depositAmount);
                    break;
                case "withdraw" :
                    System.out.print("Enter the withdraw Amount : ");
                    double withdrawnAmount = scanner.nextDouble();
                    System.out.println();
                    withdrawTransaction.executetransaction(withdrawnAmount);
                    break;
                case "balance" :
                    System.out.println("Your balance is : " + account.getBalance());
                    break;
                default :
                    System.out.println("Invalid input");
                    break;
            }
            System.out.print("Do you want to continue the transaction (Y or N) : ");
            try{
                char decision = scanner.next().charAt(0);
                if(decision == 'N'){
                    break;
                }
            }catch(Exception e){
                System.out.println("Letter must Y or N");
            }
            scanner.nextLine();
        }
        if(account instanceof SavingsAccount){
            //Cast qualifier
             ((SavingsAccount) account).addInterest();
        }


        scanner.close();
    }

}
