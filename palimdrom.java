/*31. WAP in C to check string is Palindrome or not.
 i/p: s[20]= “radar”
 o/p: yes
 */

import java.util.*;

public class palimdrom {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        char []ch = str.toCharArray();
        boolean result = palimdrome(str, ch);
        System.out.println(result );

    }
        public static boolean palimdrome(String str,char[]ch){
        int j = str.length()-1;
        int i =0;
        while(i<j){
            if(ch[i]!=ch[j]){
            return false;
         }
            j--;
            i++;
        }
        System.out.println("yes");
        return true;
        
        

    }

    
}
