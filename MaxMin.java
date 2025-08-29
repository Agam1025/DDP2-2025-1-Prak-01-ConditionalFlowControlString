import java.util.Scanner;
public class MaxMin {
    public static void main(String[] args) {
        Scanner angka = new Scanner(System.in);

        System.out.println("masukkan 4 angka dengan spasi :");
        int Angka1 = angka.nextInt();
        int Angka2 = angka.nextInt();
        int Angka3 = angka.nextInt();
        int Angka4 = angka.nextInt();

        int max = Math.max(Math.max(Angka1, Angka2), Math.max(Angka3, Angka4));
        int min = Math.min(Math.min(Angka1, Angka2), Math.min(Angka3, Angka4));
        System.out.println("Nilai max = " + max);
        System.out.println("Nilai min = " + min);
        angka.close();
    }
}
