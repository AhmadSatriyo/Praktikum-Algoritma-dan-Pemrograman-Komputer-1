
import java.util.Scanner;

    public class myNomorboomP3T {
    public static void main(String[] args) {
        
        int tebakan;
        int angkaBoom = (int) (Math.random() * 50) + 1;
        int percobaan = 0;
        
        Scanner masukan = new Scanner(System.in);
        
        System.out.println("Game Nomor Boom!!");
        System.out.println("Tebak angka bulat ini!!");
        System.out.println("Angka ada di antara 1-50");
        System.out.println("");
 
        do {
            
            System.out.print("Masukkan tebakan anda : ");
            tebakan = masukan.nextInt();
            percobaan++;
        
            if (tebakan < 1 || tebakan > 50) {
                System.out.println("Angka Boom ada di antara 1-50!");
            }
            else if (tebakan < angkaBoom) {
                System.out.println("Naik!");
            }
            else if (tebakan > angkaBoom) {
                System.out.println("Turun!");
            }
            
        } while (tebakan != angkaBoom);
        
        System.out.println("");
        System.out.println("Boom!");
        System.out.println("Angka yang benar adalah : " + angkaBoom);
        System.out.println("Yey! Selamat!! Kamu telah berhasil dalam " + percobaan + " kali percobaan");
        
        }
    }
