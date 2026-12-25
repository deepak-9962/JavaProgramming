package Prac;

import java.util.*;
public class SumToNUsingRecursion {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(sum(n));

    }
    static public int sum(int n){
        if(n == 0) return 0;
        return n + sum(n-1);
    }
}
