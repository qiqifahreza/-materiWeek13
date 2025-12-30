public class faktorial {

    public int hitungFK(int n){
        if (n == 1) {
            System.out.println(n+" ");
            return 1;
        }
        else {
            System.out.print(n+" ");
            return n * hitungFK(n-1);
        }
    }

    public static void main(String[] args) {
        faktorial w = new faktorial();
        System.out.println(w.hitungFK(5));
    }
}




