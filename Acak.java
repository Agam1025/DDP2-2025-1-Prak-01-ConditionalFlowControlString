import java.util.Scanner;
import java.util.Random;

public class Acak {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Masukkan sebuah kalimat :");
        String kalimat = input.nextLine();
        int panjang = kalimat.length();

        int awal = rand.nextInt(panjang - 1);
        int akhir = rand.nextInt(panjang - awal) + awal + 1;
        String hasil = kalimat.substring(awal, akhir);
        
        System.out.println("apa substring dari indeks " + awal + " adalah " + akhir);
        String tebakan = input.nextLine();

        if (tebakan.equals(hasil)) {
            System.out.println("GACORRR, jawaban kamu bener bangett!");
        } else {
            System.out.println("YAHH SAYANG BANGETT, tebakan kamu salah. Jawaban yang benar adalah: " + hasil);
        }
        
    }
}
