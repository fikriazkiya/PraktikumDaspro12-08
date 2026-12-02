public class hitungBalokTanpaFungsi08 {
    public static void main(String[] args) {
        int p, l, t, permukaan, vol;

        // Balok 1
        p = 4; l = 3; t = 5;
        permukaan = 2 * (p * l + p * t + l * t);
        vol = p * l * t;
        System.out.println("Balok 1 (4 x 3 x 5)");
        System.out.println("Luas permukaan = " + permukaan);
        System.out.println("Volume = " + vol);

        // Balok 2
        p = 6; l = 2; t = 7;
        permukaan = 2 * (p * l + p * t + l * t);
        vol = p * l * t;
        System.out.println("Balok 2 (6 x 2 x 7)");
        System.out.println("Luas permukaan = " + permukaan);
        System.out.println("Volume = " + vol);

        // Balok 3
        p = 10; l = 8; t = 3;
        permukaan = 2 * (p * l + p * t + l * t);
        vol = p * l * t;
        System.out.println("Balok 3 (10 x 8 x 3)");
        System.out.println("Luas permukaan = " + permukaan);
        System.out.println("Volume = " + vol);
    }

}