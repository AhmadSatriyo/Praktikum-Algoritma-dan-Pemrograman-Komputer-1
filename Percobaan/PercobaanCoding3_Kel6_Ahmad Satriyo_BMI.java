import java.util.Scanner;
public class myCekbmi_P3 {

 
    public static void main(String[] args) {
        double bmi;
        double beratBadan;
        double tinggiBadan;
        Scanner masukan = new Scanner(System.in);
        String badan;
        
        System.out.print("Masukkan berat badan anda (kg) : ");
        beratBadan = masukan.nextDouble();
        System.out.print("Masukkan tinggi badan anda (m) : ");
        tinggiBadan = masukan.nextDouble();
        
        bmi = beratBadan/(tinggiBadan * tinggiBadan);
        
        if (bmi >= 30 ) {
            badan = "Obesitas";
        }
        else if (bmi <= 29.9 && bmi >= 25) {
        badan = "Overweight";
    }
        else if ( bmi <= 24.9 && bmi >= 18.5) {
            badan = "normal";
        }
        else {
            badan = "kurus";
        }
        System.out.println("");
        System.out.println("BMI anda adalah      : " + bmi);
        System.out.println("Anda termasuk dalam  : " + badan);
    }
    
}
