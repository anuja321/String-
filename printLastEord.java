/*25.WAP in C to print last word from string using goto.
 i/p: char s[20]=”vector india coding ”;
 o/p: coding 
 */

import java.util.*;
public class printLastEord {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        int i = str.length() - 1;

        // skip trailing spaces
        while (i >= 0 && str.charAt(i) == ' ') {
            i--;
        }

        // print last word in reverse order
        while (i >= 0 && str.charAt(i) != ' ') {
            System.out.print(str.charAt(i));
            i--;
        }
    }

 }
    

