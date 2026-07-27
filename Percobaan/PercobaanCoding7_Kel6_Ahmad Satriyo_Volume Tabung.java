import java.util.Scanner;
public class p8_rataRata {
    
    public static void main(String[] args) {
       Scanner masukan = new Scanner(System.in);
       
       double sum = 0;
       
       System.out.print("Masukkan banyak data yang akan dihitung rata-ratanya : ");
       int panjang = masukan.nextInt();
       
       double[] rataRata = new double[panjang];
       
       for(int i = 0; i < rataRata.length; i++) {
           System.out.print("Masukkan data ke-" + (i+1) + " (indeks ke-" + i + ") : ");
           rataRata[i] = masukan.nextDouble();
           
           sum = sum + rataRata[i];
       }
       
       sum = sum/panjang;
       
       System.out.println("Rata-rata data kamu yang berjumlah " + panjang + " adalah : " + sum);
       
       
       
    }
    
}
