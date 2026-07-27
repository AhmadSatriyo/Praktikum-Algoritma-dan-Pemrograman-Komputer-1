import java.util.Scanner;

class fibonacci {
    public static void main (String [] args) {
        Scanner masukan = new Scanner(System.in);
      
        int n, a, b, c, i;
        a = 0;
        b = 0;
        c = 0;
      
        System.out.print("Masukkan n : ");
        n = masukan.nextInt();

        for (i = 0; i < n; i++) {
            
            if (i < 2) {
                a = i;
                c = a + b;
            } else {
                c = a + b;
                a = b;
                b = c;
            }

            if (i < n - 1)
                System.out.print(c + ", ");
            else
                System.out.print(c);
        }
    }
}
