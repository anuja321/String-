/*48. WAP in C to delete palindrome word from string.
 i/p: char s[20]=”laxmi madam vector ”
 o/p: char s[20]=”laxmi vector"
 */
import java.util.*;
public class deletePolindrome {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        char []ch = str.toCharArray();
        String result = palimdrome(str);
        System.out.println(result );

    }
     public static String palimdrome(String str) {

    String[] words = str.split(" ");
    String result = "";

    for (String word : words) {

        int i = 0;
        int j = word.length() - 1;
        boolean isPalindrome = true;

        while (i < j) {
            if (word.charAt(i) != word.charAt(j)) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }

        // keep only NON-palindrome words
        if (!isPalindrome) {
            result = result + word + " ";
        }
    }

    return result.trim();
}
}