/*38. WAP in C to find largest words in string.
 i/p: char s[20]=”123 vector c ds”;
 o/p: vector

*/
import java.util.Scanner;

public class largestWord {
     public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();
        
       /*  int maxLen = 0;
        int currLen = 0;
        int endIndex = 0; // end index of largest word

        for(int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                currLen++;
                if (currLen < maxLen) {
                    maxLen = currLen;
                    endIndex = i;
                }
            } else {
                currLen = 0;
            }
        }

        // extract largest word
        String largest = str.substring(endIndex - maxLen + 1, endIndex + 1);

        System.out.println("Largest word = " + largest);
*/
        String[] words = str.split(" ");
        String largest = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > largest.length()) {
               largest = words[i];
            }
        }
        System.out.println(largest);








    }
}

    