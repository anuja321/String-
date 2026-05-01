/* 24.WAP in C to print first word from string using goto.
 i/p: char s[20]=”vector india pvt”;
 o/p: ve
 */

import java.util.*;
public class printFirst {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int i =0;

         while (i < str.length() && str.charAt(i) != ' ') {
            System.out.print(str.charAt(i));
            i++;
        }
    }
    
}
