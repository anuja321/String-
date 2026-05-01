/*51.WAP in C to delete largest word from string.
 i/p: char s[20]=”c vector ds coder”
 o/p: char s[20]= vector;
 */
import java.util.*;
public class deleteLargestWord {
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();

        String []words = str.split(" ");
        String largest = words[0];
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > largest.length()) {
               largest = words[i];
            }
        }
        System.out.println(largest);



    }
    
}
