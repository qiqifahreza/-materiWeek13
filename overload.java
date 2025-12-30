
import java.util.Scanner;

public class overload{
    public int hitungLuas(int n){
        return n * n;

    }
    public int hitungLuas(int x, int y){
        return x * y;
    }
    public static void main(String[] args){
        Scanner ns = new Scanner(System.in);
        overload w = new overload();
        int sisi, panjang, lebar;
        System.out.println("masukkan sisi: ");
        sisi = ns.nextInt();
        System.out.println("luas persegi = "+ w.hitungLuas(sisi));

        System.out.println("masukkan panjang: ");
        panjang = ns.nextInt();

        System.out.println("masukkan lebar: ");
        lebar = ns.nextInt();

        System.out.println("luas persegi panjang = "+ w.hitungLuas(panjang, lebar));
        

        ns.close();


    }
}