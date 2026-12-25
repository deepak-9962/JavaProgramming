package Prac;
import java.util.Scanner;
public class LeftRotate {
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
        int[] arrr = new int[k];

        for(int i = 0; i < k; i++){ //copying or shifting
            arrr[i] = arr[i];
        }

        for(int i = 0; i < n - k; i++){//moving
            arr[i] = arr[i + k];
        }
        for(int i = 0; i < k; i++){//combining
            arr[i + n - k] = arrr[i];
        }

        for(int i = 0; i < n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}