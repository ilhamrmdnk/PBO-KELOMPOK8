public class BankAccount {

    private String namaPemilik;
    private int saldo;

    public BankAccount(String namaPemilik, int saldo) {
        this.namaPemilik = namaPemilik;
        this.saldo = saldo;
    }

    // method tarik saldo
    public void tarikSaldo(int jumlah) throws InsufficientBalanceException {

        if (jumlah > saldo) {
            throw new InsufficientBalanceException(
                "Saldo tidak mencukupi! Saldo anda hanya Rp " + saldo
            );
        }

        saldo -= jumlah;
        System.out.println("Penarikan berhasil sebesar Rp " + jumlah);
        System.out.println("Sisa saldo: Rp " + saldo);
    }
}