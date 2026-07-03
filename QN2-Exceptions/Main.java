public class Main {

    public static void main(String[] args) {

        Account account = new Account();

        try {

            account.withdraw(600000);

        } catch (InsufficientFundsException e) {

            System.out.println(e.getMessage());

        }

    }
}