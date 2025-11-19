
import java.util.Scanner;

public class Soal_UTS_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Menghitung Gaji Bersih");
        System.out.println("Masukkan Gaji Pokok");
        double gaji_Pokok = sc.nextDouble();
        System.out.println("Masukkan Tunjangan Transport");
        double tunjangan_Transport = sc.nextDouble();
        System.out.println("Masukkan Tunjangan Makan");
        double tunjangan_Makan = sc.nextDouble();

        double gaji_Potong = gaji_Pokok * 0.10;
        double gaji_Pajak = gaji_Pokok - gaji_Potong;

        double gaji_Bersih = gaji_Pajak + tunjangan_Transport + tunjangan_Makan;

        System.out.println("Total Gaji Bersih Anda adalah =" +gaji_Bersih);
        

    }

}