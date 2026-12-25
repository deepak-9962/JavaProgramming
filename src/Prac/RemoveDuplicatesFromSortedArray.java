package Prac;
import java.util.Scanner;
public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int n = sc.nextInt();
        int[] arr = new int[n];

        if(n == 0) return;

        for(int i  = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int i = 1; int j = 1;
        while(i < n){
            if(arr[i - 1] != arr[i]){
                arr[j] = arr[i];
                i++;j++;
            }
            else i++;
        }
        for(int p = 0; p < j; p++){
            System.out.print(arr[p] +" ");
        }
    }
}
