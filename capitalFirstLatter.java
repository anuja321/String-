/*22.WAP in C to Capitalize first letter of word in string.
 i/p: char s[30]= “pawan coding sirji ”
 o/p: Pawan C
 */
import java.util.*;
public class capitalFirstLatter {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] ch = str.toCharArray();

        /* 
        // capitalize first letter
        if (ch[0] >= 'a' && ch[0] <= 'z') {
            ch[0] = (char)(ch[0] - 32);
        }

        // capitalize after space
        for (int i = 0; i < ch.length - 1; i++) {
            if (ch[i] == ' ' && ch[i + 1] >= 'a' && ch[i + 1] <= 'z') {
                ch[i + 1] = (char)(ch[i + 1] - 32);
            }
        }

        System.out.println(new String(ch));
    */
   
        // capitalize first character
        ch[0] = Character.toUpperCase(ch[0]);

        // capitalize after space
        for (int i = 0; i < ch.length - 1; i++) {
            if (ch[i] == ' ') {
                ch[i + 1] = Character.toUpperCase(ch[i + 1]);
            }
        }

        System.out.println(new String(ch));
    }
}


    
    
