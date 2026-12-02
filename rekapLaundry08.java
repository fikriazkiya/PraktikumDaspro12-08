import java.util.Scanner;

public class rekapLaundry08 {

    // 1. Menginput berat cucian: setiap layanan, setiap hari
    static int[][] inputData(String[] layanan, String[] hari) {
        Scanner input = new Scanner(System.in);
        int[][] data = new int[layanan.length][hari.length];

        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
        input.close();
        return data;
    }

    // 2. Menampilkan seluruh data dalam bentuk tabel
    static void tampilTabel(String[] layanan, int[] harga, String[] hari, int[][] data) {
        System.out.print("Layanan\t\tHarga\t");
        for (int j = 0; j < hari.length; j++) {
            System.out.print(hari[j] + "\t");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\t" + harga[i] + "\t");
            for (int j = 0; j < hari.length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // 3. Total berat satu layanan selama 6 hari
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total = total + data[idxLayanan][j];
        }
        return total;
    }

    // 4. Menampilkan layanan dengan total berat tertinggi
    static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idxMaks = 0;
        int totalMaks = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > totalMaks) {
                totalMaks = total;
                idxMaks = i;
            }
        }
        System.out.println("Layanan tertinggi: " + layanan[idxMaks] + " (" + totalMaks + " kg)");
    }

    // 5. Mengembalikan indeks hari dengan total berat terbesar
    static int hariTersibuk(int[][] data) {
        int idxMaks = 0;
        int totalMaks = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari = totalHari + data[i][j];
            }
            if (totalHari > totalMaks) {
                totalMaks = totalHari;
                idxMaks = j;
            }
        }
        return idxMaks;
    }

    // 6. Pendapatan tiap layanan dan total pendapatan
    static void tampilPendapatan(String[] layanan, int[] harga, int[][] data) {
        int totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalPendapatan = totalPendapatan + pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        int[][] data = inputData(layanan, hari);

        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        tampilTabel(layanan, harga, hari, data);

        System.out.println("\nTotal berat per layanan:");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(layanan, data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        System.out.println("\nPendapatan:");
        tampilPendapatan(layanan, harga, data);
        

    }
}