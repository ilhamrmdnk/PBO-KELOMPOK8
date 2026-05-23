public class Main {

    public static void main(String[] args) {

        BankAccount rekening = new BankAccount("Haikal", 200000);

        try {

            // mencoba menarik Rp 500.000
            rekening.tarikSaldo(500000);

        } catch (InsufficientBalanceException e) {

            System.out.println("Exception ditangani:");
            System.out.println(e.getMessage());

        }

        System.out.println("Program selesai dijalankan.");
    }
}