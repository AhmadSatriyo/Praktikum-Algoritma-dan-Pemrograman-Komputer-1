import java.util.Scanner;

public class myKalkulator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double a, b, c = 0, hasil = 0;
        String namaOperasi = "", nilai;
        boolean valid = true;
        int kodeOperasi;
        
        System.out.println("==============================================");
        System.out.println("Selamat datang di program kalkulator sederhana");
        System.out.println("==============================================");
        
        System.out.println("");
        
        System.out.println("==============================================");
        System.out.println("Operasi yang dapat dilakukan: ");
        System.out.println("1. Penjumlahan (a + b)");
        System.out.println("2. Pengurangan (a - b)");
        System.out.println("3. Perkalian (a * b)");
        System.out.println("4. Pembagian (a / b)");
        System.out.println("5. Perpangkatan (a ^ b). (a, b >= 0)");
        System.out.println("6. Perakaran (a ^ (b / c)). (a, b, c >= 0)");
        System.out.println("7. Modulus (a % b)");
        System.out.println("==============================================");
        
        System.out.println("");
        
        do {
        System.out.print("Operasi apa yang ingin Anda lakukan? ");
        kodeOperasi = input.nextInt();
        
        if (kodeOperasi < 1 || kodeOperasi > 7) {
        System.out.println("Pilihan tidak valid, coba lagi!");
        }
        
        } while (kodeOperasi < 1 || kodeOperasi > 7);
        
        System.out.println("");
        
        System.out.print("Masukkan angka a : ");
        a = input.nextDouble();
        System.out.print("Masukkan angka b : ");
        b = input.nextDouble();
        
        switch (kodeOperasi) {
            case 1 : 
                hasil = a + b; namaOperasi = "Penjumlahan";
            break;
            
            case 2 : 
                hasil = a - b; namaOperasi = "Pengurangan";
            break;
            
            case 3 :
                hasil = a * b; namaOperasi = "Perkalian";
            break;
            
            case 4 : 
                namaOperasi = "Pembagian";
                if (b == 0) {
                    valid = false;
                }
                else {
                    hasil = a / b;
                }
            break;
            
            case 5 : 
                namaOperasi = "Perpangkatan";
                if (a > 0 && b >= 0) {
                    hasil = Math.pow(a, b);
                }
                else if (a == 0 && b > 0) {
                    hasil = Math.pow(a, b);
                }
                else if (a == 0 && b == 0) {
                    valid = false;
                }
                else {
                    valid = false;
                }
            break;
            
            case 6 : 
                namaOperasi = "Perakaran";
                System.out.print("Masukkan nilai c : "); 
                c = input.nextDouble();
                
                if ((a > 0 && b >= 0 && c > 0) || (a == 0 && b > 0 && c > 0)) {
                    hasil = Math.pow(a, b / c);
                } 
                else {
                    valid = false;
                }
            break;
            
            case 7 :
                namaOperasi = "Modulus";
                if (b == 0){
                    valid = false;
                }
                else {
                    hasil = a % b;
                }
            break;
        }
        
        System.out.println("");
        
        nilai = (hasil > 0) ? "Positif" : "0 atau Negatif";
        
        System.out.println();
        System.out.println("==============================================");
        System.out.println("Nilai a adalah              : " + a);
        System.out.println("Nilai b adalah              : " + b);
        System.out.println("Operasi yang dipilih adalah : " + namaOperasi);
        
        if (valid) {
            System.out.println("Hasil operasi adalah        : " + hasil);
            System.out.println("Hasil bernilai              : " + nilai);
        }
        else {
            System.out.println("Hasil operasi adalah        : Tidak valid");
            System.out.println("Hasil bernilai              : Tidak valid");
            
        }
        System.out.println("==============================================");
    }
    
}