import java.util.Scanner;
public class ColorSort {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int l = 0, r = arr.length - 1, i = 0;
        while(i <= r){
            if(arr[i] == 0){
                swap(arr,i,l);
                i++;
                l++;
            }
            else if(arr[i] == 1){
                i++;
            }
            else if(arr[i] == 2){
                swap(arr, i, r);
                r--;
            }

        }

        for (int num : arr) {
            System.out.println(num);
        }


    }

    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
