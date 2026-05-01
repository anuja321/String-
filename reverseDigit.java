/*42.WAP in C to reverse word having digit in string.
 i/p: char s[20]=“coding 123abc vector ptr1”;
 o/p: cha
 */

import java.util.*;

public class reverseDigit {
    public static void main (String []args ){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();

      
         String[] words = str.split(" ");

         for (int i = 0; i < words.length; i++) {
            char[] ch = words[i].toCharArray();
            int j = 0;
            int k = ch.length - 1;

            while (j < k) {
            char temp = ch[j];
            ch[j] = ch[k];
            ch[k] = temp;
             j++;
             k--;
            }

        System.out.print(new String(ch) + " ");
     }
    }
}



                        
                        

