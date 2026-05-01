/*44.WAP in C to check substring is present in a
main string or not using nested while loop.
 i/p: char m[20]=”123 abc”, s[10]=”abc”;
 o/p: yes

 */

import java.util.*;

public class checkSubString {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s1 = sc.nextLine();
        char[] ch = s1.toCharArray();

        System.out.println("Enter the string:");
        String s2 = sc.nextLine();
        char[] ch1 = s2.toCharArray();

        boolean result  = Substring(ch,ch1);
        System.out.println(result);

    }
        public static boolean Substring(char []ch,char[]ch1 ){

            for(int i =0; i<ch.length-ch1.length;i++){
                int j =0;
            while (j < ch1.length && ch[i + j] == ch1[j]) {
                j++;
            }
            if (j == ch1.length) {
                return true;
            }
        }
        return false;
        }
}
