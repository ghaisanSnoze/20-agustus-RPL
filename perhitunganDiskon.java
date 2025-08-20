
import java.util.Scanner;

public class perhitunganDiskon {
    public static void main(String[] args) {
        double totalBeli,diskon,hargaAkhir,bayar,kembali;
        Scanner input = new Scanner (System.in);
        System.out.println("total barang belanjaan");
        totalBeli = input.nextDouble();

        if(totalBeli >500000){
            System.out.println("mendapatkan diskon 20%");
            diskon = 0.2*totalBeli;
        }else if (totalBeli >300000){
        System.out.println("anda mendapatkan diskon 15%");
        diskon = 0.15*totalBeli;
        }else if(totalBeli >100000){
        System.out.println("mendapatkan diskon 10%");
        diskon = 0.1*totalBeli;
        }else{
            System.out.println("anda tidak mendapatkan diskon");
            diskon = 0;
        }

        hargaAkhir = totalBeli - diskon;
        System.out.println("harga akhir sebesar"+hargaAkhir);
        System.out.println("masukan pembayaran");
        bayar = input.nextDouble();
        kembali = bayar-hargaAkhir;
        System.out.println("kembalian anda sebesar"+kembali);
}
}
