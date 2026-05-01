/*33. WAP in C to delete duplicate char from string.
 i/p: s[20]=”abc abc ppp 122”
 o/p : abc p12
 */
import java.util.*;
public class deleteDuplicateChar {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (result.indexOf(ch) == -1) {
                result = result + ch;
            }
        }

        System.out.println(result);



            /*char[] ch = str.toCharArray();
            String res = "";

            for (int i = 0; i < ch.length; i++) {
                boolean found = false;

                for (int j = 0; j < i; j++) {
                    if (ch[i] == ch[j]) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    res = res + ch[i];
                }
            }

            System.out.println(res);

                    */


        

    }
    
}
