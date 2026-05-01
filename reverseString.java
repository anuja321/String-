/*10.WAP in C to reverse string using while loop .
 i/p: char s[10]=”gnidoc 321”;
 o/p: 123 coding 
 */

import java.util.*;
public class reverseString {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
         String result =reverse(str);
        System.out.print(result );

    }
        public static String reverse(String str){
        char []ch = str.toCharArray();
        int i =0;
        int j = str.length()-1;
        while (i<j){
            char temp = ch[i];
            ch[i]= ch[j];
            ch[j]= temp;
            i++;

            j--;
        }
        return new String(ch);


    }
    
}
