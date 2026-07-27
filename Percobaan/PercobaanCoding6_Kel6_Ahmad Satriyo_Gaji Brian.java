import java.util.Scanner;
public class p7_tabung {

    public static void main(String[] args) {
        
        Scanner masukan = new Scanner(System.in);
        
        System.out.print("masukkan jari-jari tabung : ");
        int r = masukan.nextInt();
        
        System.out.print("Masukkan tinggi tabung : ");
        int t = masukan.nextInt();
        
        double v = volumeTabung(r,t);
        System.out.println("Volumenya adalah : " + v);
    
    }
    public static double volumeTabung(int r, int t) {
        
        return Math.PI * r * r * t;
    } 
}
