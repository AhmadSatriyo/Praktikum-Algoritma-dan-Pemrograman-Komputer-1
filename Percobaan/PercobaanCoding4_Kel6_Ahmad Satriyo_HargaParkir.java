import java.util.Scanner;

public class myHargaParkir_P4 {

    public static void main(String[] args) {
        int roda, jam, harga;
        
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan roda kendaraan Anda : ");
        roda = input.nextInt();

        System.out.print("Masukkan lama anda ingin parkir : ");
        jam = input.nextInt();
        
        switch(roda){
            case 2:
                if (jam <= 2){
                    harga = jam*2000;
                }
                else {
                    harga = 2*2000 + ((jam-2)* 1000);
                }
            break;
            
            case 4:
                if (jam <= 2) {
                    harga = jam*5000;
                }
                else {
                    harga = 2*5000 + ((jam-2) * 3000);
                }
            break;
            
            default:
                System.out.println("Mohon masukkan roda kendaraan Anda dengan benar");
                harga = 0;
                
            
        }
        System.out.println("Kendaraanmu adalah roda : " + roda);
        System.out.println("Kamu parkir selama : " + jam + " jam");
        System.out.println("Total harga parkir kamu adalah : " + harga);
        
        
    }
    
}