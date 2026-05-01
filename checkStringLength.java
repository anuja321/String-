/*9.WAP in C to check string lenght is strong or not.
 i/p: char s[10]= ”vector”;
 o/p: 6 is not strong number 
 */
import java.util.*;
public class checkStringLength {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();

        int n = str.length();

        int sum =0;

        for(int i =1; i<n;i++){
            if(n%i ==0){
                sum = sum+i;


            }

        }if(sum == n){
            System.out.println(n+" is a strong length");
        }else{
            System.out.println(n+ " is not a strong length");
    }
}
}
