package Prac;
import java.util.Scanner;
public class RemoveDuplicateFromUnsortedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int n = sc.nextInt();
        int[] arr = new int[n];

        if(n == 0) return;

        for(int i  = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++){
            boolean dup = false;
            for(int j = 0; j < i; j++){
                if(arr[i] == arr[j]){
                    dup = true;
                }
            }
            if(dup) continue;
            else System.out.print(arr[i] + " ");
        }
    }
}
