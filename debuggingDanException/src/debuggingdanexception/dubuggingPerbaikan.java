
package debuggingdanexception;

import java.util.Scanner;

public class dubuggingPerbaikan {

    static Scanner input = new Scanner(System.in);

    // Method untuk input80 dan validasi nilai
    static int inputNilai(String pesan) {
        int nilai;

        while (true) {
            try {
                System.out.print(pesan);

                String data = input.nextLine();
                nilai = Integer.parseInt(data);

                if (nilai >= 0 && nilai <= 100) {
                    return nilai;
                } else {
                    System.out.println(
                        "Error: Nilai harus antara 0 sampai 100."
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: Input harus berupa bilangan bulat."
                );
            }
        }
    }

    public static void main(String[] args) {

        try {
            // Input nilai melalui method
            int nilai1 = inputNilai("Masukkan nilai 1: ");
            int nilai2 = inputNilai("Masukkan nilai 2: ");
            int nilai3 = inputNilai("Masukkan nilai 3: ");

            // Menampilkan nilai untuk debugging
            System.out.println("\n=== HASIL DEBUGGING ===");
            System.out.println("Nilai 1: " + nilai1);
            System.out.println("Nilai 2: " + nilai2);
            System.out.println("Nilai 3: " + nilai3);

            // Menghitung total dan rata-rata
            int total = nilai1 + nilai2 + nilai3;
            double rataRata = total / 3.0;
            System.out.println("Rata-rata: " + rataRata);

            // Menentukan status kelulusan
            if (rataRata >= 75) {
                System.out.println("Status: Lulus");
            } else {
                System.out.println("Status: Tidak Lulus");
            }

        } finally {
            input.close();
            System.out.println("Program selesai.");
        }
    }
}
