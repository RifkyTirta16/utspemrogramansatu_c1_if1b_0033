
import java.util.Scanner;

public class Soal_UTS_2 {
    public static void main(String[] args){
        double gaji_Pokok = 0, gaji_Potong = 0, gaji_Tahunan = 0, Kesehatan = 0, kesehatan_Setahun = 0, gaji_Bersih = 0;
        double tunjangan_Transport = 0, tunjangan_Makan = 0;
        Scanner sc = new Scanner(System.in);
       
        while (true) {
    
        
    
        System.out.println("Pilih Menu");
        System.out.println("1. Hitung Gaji Per Bulan");
        System.out.println("2. Hitung Gaji Per Tahun");
        System.out.println("3. Total Potongan Kesehatan Setahun");
        System.out.println("4. Keluar Program");
        System.out.print("Masukkan Pilihan = ");

        int pilihan = sc.nextInt();

        switch (pilihan) {
    
            case 1:
                System.out.println("Menghitung Gaji Per Bulan");
                System.out.print("Masukkan Gaji Pokok: ");
                gaji_Pokok = sc.nextDouble();
                System.out.print("Masukkan Tunjangan Transport: ");
                tunjangan_Transport = sc.nextDouble();
                System.out.print("Masukkan Tunjangan Makan: ");
                tunjangan_Makan = sc.nextDouble();

                gaji_Potong = gaji_Pokok * 0.10; 
                double gaji_Pajak = gaji_Pokok - gaji_Potong;

                gaji_Bersih = gaji_Pajak + tunjangan_Transport + tunjangan_Makan;
                

                if (gaji_Bersih <= 5000000) {
                    System.out.println("Pendapatan Rendah Gaji Bersih per bulan:" + gaji_Bersih);
                } else if (gaji_Bersih <= 10000000) {
                    System.out.println("Pendapatan Sedang Gaji Bersih per bulan:" + gaji_Bersih);
                } else {
                    System.out.println("Pendapatan Besar Gaji Bersih per bulan:" + gaji_Bersih);
                }
                break;

            case 2:
                
                if (gaji_Bersih <= 0) {
                    System.out.println("Data Tidak Tersedia.");
                } else {
                    gaji_Tahunan = gaji_Bersih * 12;
                    System.out.println("Gaji Bersih per tahun: " + gaji_Tahunan);
                    if (gaji_Tahunan <= 5000000) {
                        System.out.println("Pendapatan Rendah Gaji Bersih per tahun: " + gaji_Tahunan);
                    } else if (gaji_Tahunan <= 10000000) {
                        System.out.println("Pendapatan Sedang Gaji Bersih per tahun: " + gaji_Tahunan);
                    } else {
                        System.out.println("Pendapatan Besar Gaji Bersih per tahun: " + gaji_Tahunan);
                    }
                }
                break;

            case 3:
                System.out.println("Total Potongan Kesehatan Setahun");
                System.out.print("Masukkan potongan kesehatan per bulan: ");
                Kesehatan = sc.nextDouble();
                kesehatan_Setahun = Kesehatan * 12;
                System.out.printf("Potongan kesehatan per tahun:"+ kesehatan_Setahun);
                break;

            case 4:
                System.out.println("Keluar Program");
                sc.close();
                return;

            default:
                System.out.println("Pilihan tidak valid.");
                break;
        }

       
        }
    }
}
