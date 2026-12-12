public class BankDemo{
    public static void main(String [] args){
        checkingAccount c = new checkingAccount(101);
        System.out.println("depositando 500 papi");
        c.deposit(500.00);

        try{
            System.out.println("\nquitando 100");
            c.withdraw(100.00);
            System.out.println("\nquitando 600");
            c.withdraw(600.00);
        }catch(InsufficientFundsException e){
            System.out.println("te quedaste corto, me debes "+ e.getAmount());
            e.printStackTrace();
        }
    }
}