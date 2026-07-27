luas lingkaran
//pertemuan 2
public class luasLingkaran {
    
    public static void main(String[] args) {
        
        double PHI = 3.14;                                   //jika tipe data diganti menjadi "int", maka akan error karena itu berbentuk desimal, tapi jika diubah menjadi "3", maka akan bisa.
        double jarijari, luas, luasPangkat;                  //jika tipe data diganti menjadi "int", maka akan error karena variabel "PHI" berbentuk double, sedangkan hasilnya berbentuk int, maka tipe data hasil harus lebih lebar daripada komponennya.
        
        System.out.println("Menghitung Luas Lingkaran");
        
        jarijari = 7;
        luas = PHI * jarijari * jarijari;
        System.out.println("Luas Lingkaran : " + luas);
        
        //mencoba menghitung luas lingkaran menggunakan pangkat atau Math.pow 
        luasPangkat = PHI * Math.pow(jarijari, 2);  //(a,b) a adalah variabel atau angka yang ingin dipangkatkan dan b adalah pangkat yang diinginkan
        System.out.println("Luas Lingkaran Pakai Pow : " + luasPangkat);
    }
    
}