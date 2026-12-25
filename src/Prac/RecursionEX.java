public class RecursionEX {

    static void r(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        r(n-1);
        System.out.println(n);
    }
    public static void main(String args[]){
        r(5);

    }
}
