/*20. WAP in C to insert ‘p’ at 0th index , ‘q’ at 1st
index in same string using goto .
 i/p: char s[10]=”123456”
 o/p: pq123456
 */
import java.util.*;
public class insertString {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();


       /*//By using StringBuild method;
        StringBuilder sb = new StringBuilder(s);
        sb.insert(0,'p');
        sb.insert(1,'q');

        System.out.println(sb);
    */
        
        char[] ch = new char[s.length() + 2];

        // copy string into char array
        for (int i = 0; i < s.length(); i++) {
            ch[i] = s.charAt(i);
        }

        int len = s.length();

        // shift characters right by 2 positions
        for (int i = len - 1; i >= 0; i--) {
            ch[i + 2] = ch[i];
        }

        // insert characters
        ch[0] = 'p';
        ch[1] = 'q';

        // print result
        for (int i = 0; i < len + 2; i++) {
            System.out.print(ch[i]);
        }
    }
}




      
 