
import java.util.*;

public class removeDuplicate {
    public static void main (String []args ){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine ();
        int n = str.length();
        String result="";
        String s =removeDuplicates(str);
        System.out.println(s);

    }
        
   /*    for (int i = 0; i<n ; i++){
         char ch = str.charAt(i);
        if(result.indexOf(ch) == -1){
            result += ch;
        }
        }
        System.out.println(result);
    }
*/


    public static String removeDuplicates(String str){
    boolean[] freq = new boolean[256]; // for all ASCII characters
    StringBuilder sb = new StringBuilder();

    for(int i = 0; i < str.length(); i++){
        char ch = str.charAt(i);

        if(freq[ch] == false){    // first time ch is seen
            sb.append(ch);        // add to result
            freq[ch] = true;      // mark as visited
        }
    }
     return sb.toString();
}
              
    }




