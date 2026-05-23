// Exception handling selesai
import java.util.Scanner;

public class ValidasiUmur {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan umur Anda: ");
            String umurInput = input.nextLine();

            // ubah stringnya jadi integer
            int umur = Integer.parseInt(umurInput);

            System.out.println("Umur Anda adalah " + umur + " tahun");

        } catch (NumberFormatException e) {
            System.out.println("Error: Umur harus berupa angka!");
        }

        input.close();
    }
}