import java.util.Scanner;

public class rekapLaundry08SoalB {
    static Scanner input = new Scanner(System.in);


    static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = input.nextInt();
            input.nextLine();  
        }
    }

  
    static int[][] inputData(String[] layanan, int jumlahHari) {
        int[][] data = new int[layanan.length][jumlahHari];

        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat " + layanan[i] + " Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
        return data;
    }

  
    static void tampilTabel(String[] layanan, int[] harga, int[][] data) {
        System.out.print("Layanan\t\tHarga\t");
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("Hari ke-" + (j + 1) + "\t");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\t" + harga[i] + "\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total = total + data[idxLayanan][j];
        }
        return total;
    }

    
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
        System.out.print("Jumlah layanan: ");
        int jumlahLayanan = input.nextInt();
        System.out.print("Jumlah hari: ");
        int jumlahHari = input.nextInt();
        input.nextLine();  

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];

        inputLayanan(layanan, harga);
        int[][] data = inputData(layanan, jumlahHari);

        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        tampilTabel(layanan, harga, data);

        System.out.println("\nTotal berat per layanan:");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(layanan, data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxHari + 1));

        System.out.println("\nPendapatan:");
        tampilPendapatan(layanan, harga, data);

        input.close();
    }
}
