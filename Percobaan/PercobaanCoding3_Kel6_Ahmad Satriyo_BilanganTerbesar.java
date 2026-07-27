
import java.util.Scanner;

public class mySwitch_P4 {

    public static void main(String[] args) {

        String destinasi, kereta, stasiun;
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Selamat datang di aplikasi pemesanan tiket kereta antar planet, silakan pilih destinasi Anda");
        
        System.out.println("");
        
        System.out.println("Destinasi yang tersedia :");
        System.out.println("1. Jupiter");
        System.out.println("2. Mars");
        
        System.out.println("");
        
        System.out.print("Masukkan destinasi Anda : ");
        destinasi = input.nextLine();
        
        
        System.out.println("");
        
        System.out.println("Kereta yang tersedia :");
        System.out.println("1. Anggrek");
        System.out.println("2. Argopuro");
        
        System.out.println("");
        
        System.out.print("Masukkan kereta pilihan Anda : ");
        kereta = input.nextLine();
        
        switch (destinasi) {
            case "Jupiter" :
                
                switch (kereta){
                    case "Anggrek":
                        stasiun = "Malang";
                        break;
                    
                    case "Argopuro":
                        stasiun = "Ngawi";
                        break;
                    
                    default:
                        stasiun = "tidak diketahui"; 
                        break;
                }
                break;
            
            case "Mars" :
                switch (kereta){
                    case "Anggrek":
                        stasiun = "Gubeng";
                        break;
                    
                    case "Argopuro":
                        stasiun = "Sidoarjo";
                        break;
                    
                    default:
                        stasiun = "tidak diketahui";
                        break;
                }
                break;
         default:
                destinasi = "tidak diketahui";
                stasiun = "tidak diketahui";
                kereta = "tidak diketahui";
                break;
        }   
        
        System.out.println("Tujuan kamu adalah ke " + destinasi + ", dengan kereta " + kereta + ", di stasiun " + stasiun);

    }
    
}
