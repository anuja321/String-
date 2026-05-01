/*8.WAP in C to check string lenght is prime or not.
 i/p: char s[10]= ”pawan”;
 o/p: yes 5 is prime number 
 */
import java.util.*;

public class primeString {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str  = sc.nextLine();
        int n = str.length();

        int count=0;
        for (int i =1; i<=n; i++){
            if(n%i==0){
                count++;
            }
        }if(count == 2){
            System.out.println("yes "+n+" is a prime length");
        }else{
            System.out.println("No "+n+" is a  not prime length");
        }

    }
    
}
