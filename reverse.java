/*35.WAP in C to reverse all words in string.
 i/p: char s[20]=“coding sirji vector”
 o/p:char s[20]= “gnidoc ijris rotcev”
 */

import java.util.*;
public class reverse{
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
         String str = sc.nextLine();

         
        //Method Two-pointer swapping (In-place reverse)
            char[] arr = str.toCharArray();
            int i = 0, j = arr.length - 1;
            while (i < j) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
            System.out.println(new String(arr));




        /*//another method that is not reccommanded(it's not a good method Because rev += creates a new string every time.
        //This makes it O(n²) → slow for big strings.)
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
         System.out.println(rev);
        */
        


       /* //STRINGBUILDER METHOD
        StringBuilder sb = new StringBuilder(str);
        StringBuilder s= sb.reverse();
        System.out.println(s);
        */
    }
}

   
