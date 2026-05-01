/*39. WAP in C to find smallest words in string.
 i/p: char s[20]=”123 vector c ds”;
 o/p: c
 */

import java.util.*;
 public class smallestWord {
   
     public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();
        
       /*  int minLen = str.length();
        int currLen = 0;
        int end = 0; // end index of largest word

        for(int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                currLen++;
               

            }
            else {
                
                if (currLen < minLen) {
                    minLen = currLen;
                    end = i - 1;
                }
                currLen = 0; 
            }
        }

        if (currLen < minLen) {
            minLen = currLen;
            end = str.length() - 1;
        }

        for (int i = end - minLen + 1; i <= end; i++) {
            System.out.print(str.charAt(i));
        }

*/

        String[] words = str.split(" ");
        String smallest = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() < smallest.length()) {
                smallest = words[i];
            }
        }
        System.out.println(smallest);
    }
}





