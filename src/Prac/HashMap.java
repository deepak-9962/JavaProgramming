package Prac;
import java.util.Scanner;

public class HashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        java.util.HashMap<Integer, String> map = new java.util.HashMap<>();
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String num = sc.nextLine();
            map.put(i, num);
        }
        System.out.println(map);
    }
}
