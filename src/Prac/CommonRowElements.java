package Prac;
import java.util.*;
public class CommonRowElements {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int mat[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                mat[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            int element = mat[0][i];
            boolean isDuplicate=false;
            for(int k=0;k<i;k++){
                if(mat[0][k]==element){
                    isDuplicate=true;
                    break;
                }
            }
            if(isDuplicate) continue;
            boolean foundInAllRows=true;
            for(int j=1;j<n;j++){
                boolean found=false;
                for(int k=0;k<m;k++){
                    if(mat[j][k]==element){
                        found=true;
                        break;
                    }
                }
                if(!found){
                    foundInAllRows=false;
                    break;
                }
            }
            if(foundInAllRows) System.out.print(element+" ");
        }
    }
}
