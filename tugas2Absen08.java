import java.util.Locale;
import java.util.Scanner;

public class tugas2Absen08 {

    static Scanner input = new Scanner(System.in).useLocale(Locale.US);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah " + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\nDaftar setoran:");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total = total + berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksMaks = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMaks]) {
                indeksMaks = i;
            }
        }
        return indeksMaks;
    }

    public static void main(String[] args) {
        final double HARGA_PER_KG = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        int n = input.nextInt();

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\nSaldo tiap nasabah (Rp3.000/kg):");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah %d: Rp%.0f%n", i + 1, saldo);
        }

        System.out.printf("%nTotal setoran seluruh nasabah: %.2f kg%n", totalSetoran(setoran));

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.printf("Setoran terbanyak: nasabah %d (%.2f kg)%n",
                terbanyak + 1, setoran[terbanyak]);

        input.close();
    }
}