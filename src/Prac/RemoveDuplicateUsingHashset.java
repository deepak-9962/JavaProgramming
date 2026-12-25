package Prac;
import java.util.HashSet;
import java.util.Scanner;
public class RemoveDuplicateUsingHashset {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            int num = sc.nextInt();
            set.add(num);
        }

        System.out.println(set);
    }
}
