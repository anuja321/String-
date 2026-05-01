/*2.WAP in C to find lenght of string using pointer.
 i/p: basic_program , char s[20],*p;
 o/p: lenght= 13
*/

import java.util.*;
public class lengthString {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine(); 

        char [] ch = str.toCharArray();
        int count =0; int i =0; 

        while (i<ch.length){
            count ++;
            i++;

        }
            System.out.println(count);
        
    }
}
