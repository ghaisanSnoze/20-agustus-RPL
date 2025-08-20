import java.util.Scanner;

public class PercabanganSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("masukan warna lampu");
        String lampu = input.next();

        switch (lampu) {
            case "merah" :
                System.out.println("anda harus berhenti");
                break;
            case "kuning" :
                System.out.println("siap siap");
                break;
            case "hijau" :
                System.out.println("selamat jalan");
                break;
            default:
                System.out.println("silahkan periksa kembali jawaban anda");
                break;
        }
    }
}