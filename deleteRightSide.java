/*13. WAP in C to delete desired char only 2 times
from right side of given string using while loop.
 i/p: char s[20]=”abcccababc” , ch= ‘c’
 o/p: abccabab
 */
import java.util.*;

public class deleteRightSide {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();

        System.out.println("Enter the char : ");
        char ch = sc.next().charAt(0);
        
        String s ="";

        for (int i =0; i<str.length(); i++){
            if(str.charAt(i)!= ch){
                s = s + str.charAt(i);
            }
        }
        System.out.println(s);

    
}
}