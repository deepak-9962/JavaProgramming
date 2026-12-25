import java.util.Scanner;
public class CountTheNumberOfHashtag {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        int i = 0;
        int count = 0;
        while(i < str.length() ){
            char ch = str.charAt(i);
            if(ch == '#'){
                count++;
            }
            i++;
        }
        System.out.println("the number of # is "+count);
    }
}
