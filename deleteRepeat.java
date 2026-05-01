/*12.WAP in C to delete desired char from string.
 i/p:char s[20]=”acbcccab” , ch = ‘c’
 o/p: abab
 */
import java.util.*;
public class deleteRepeat {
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
