/*17. WAP in C to delete prime digit from string.
 i/p: char s[20]=”abc3456 567abc”;
 o/p: abc46 6ab
 */

import java.util.Scanner;

public class deletePrimeDigit {
     public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();
        
        String s ="";
        char []ch = str.toCharArray();
        
        for (int i =0; i<str.length();i++){
             if (ch[i] == '2' || ch[i] == '3' || ch[i] == '5' || ch[i] == '7') {
        continue;
    }
        
            s = s+str.charAt(i);
        }
        System.out.println(s);
    }
}
    
    

