package Prac;
import java.util.Scanner;
public class LeftRotateOptimal {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the K value: ");
        int k = sc.nextInt();
        k = k % n;
        LeftRotate(arr, k, n);
        for(int i = 0; i < n; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void LeftRotate(int[] arr,int k, int n ){
        reverse(arr, 0, k - 1 );
        reverse(arr, k, n -1);
        reverse(arr, 0, n - 1 );
    }

    public static void reverse(int[] arr, int start, int end){
        while(start <= end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;end--;
        }
    }
}