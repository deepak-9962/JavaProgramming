
import java.util.Scanner;
public class SwapPairInAString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder stringBuilder = new StringBuilder();

        System.out.println("enter the String: ");
        String str = sc.nextLine();
        int i=0;int j=1;

        while (i <= str.length() && j < str.length()){
            char chi = str.charAt(i);
            char chj = str.charAt(j);
            stringBuilder.append(chj);
            stringBuilder.append(chi);
            i+=2;j+=2;
        }
        if(i==str.length() - 1){
            result = result + str.charAt(i);
        }
        System.out.println(result);
    }
}
