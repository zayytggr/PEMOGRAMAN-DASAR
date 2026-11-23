
package debuggingdanexception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class belajarDanPraktek {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.println("=== PROGRAM KALKULATOR ===");

            System.out.print("Masukkan angka pertama: ");
            int angka1 = input.nextInt();

            System.out.print("Masukkan angka kedua: ");
            int angka2 = input.nextInt();

            int hasil = angka1 / angka2;

            System.out.println("Hasil pembagian: " + hasil);

        } catch (ArithmeticException e) {

            System.out.println("Error: Tidak bisa membagi dengan nol!");

        } catch (InputMismatchException e) {

            System.out.println("Error: Input harus berupa angka!");

        } finally {

            System.out.println("Program selesai.");

        }

        input.close();
    }
}
