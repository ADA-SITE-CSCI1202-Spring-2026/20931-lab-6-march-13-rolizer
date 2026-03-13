public class Main {
    public static void main(String[] args) {

        Account acc1 = new Account(1, "Ali", 1000);

        try {
            acc1.withdraw(1100);
        } catch (InvalidAmountException error) {
            System.out.println(error.getMessage());
        }

    }
}
