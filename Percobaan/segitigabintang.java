import java.util.Scanner;

public class myLoopBintang {
    public static void main (String [] args) {
        
        Scanner masukan = new Scanner(System.in);
        
        int i, n, j;
        n = 0;
        j = 0;
        
        System.out.println("=== Program Pola Segitiga Bintang ===");
        System.out.println(); 
        
        //filter masukan bilangan asli
        do {
            System.out.print("Masukkan n : "); 
            n = masukan.nextInt(); 
        } while (n <= 0);
        
        System.out.println();
        
        //segitiga membesar
        for(i = 0; i <= n; i++) {
            for(j = 0; j <= i; j++) {
                if(j == 0 || j == i) {
                    System.out.print("* ");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        //segitiga mengecil
        for(i = n; i >= 0; i--) {
            for(j = 0; j <= i; j++) {
                if(j == 0 || j == i) {
                    System.out.print("* ");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
            
        System.out.println();
        
    }
}