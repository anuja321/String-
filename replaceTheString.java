/*49.WAP in C to replace one word with another word
 i/p: char s[20]=”ab123 ab78”,
s1[10]=”ab”,s2[10]=’cs’
 o/p: char s[20]=”cs123 cs78”;


 50.50.WAP in C to replace one word with another word
in string [word lenght -> same or diffrent]
 i/p: char s[30]=”pf123 pf78 pf”,
s1[10]=”pf”,s2[10]=’printf’ ;
 o/p: char s[20]=”printf123 printf78 printf”;

 */
import java.util.*;
public class replaceTheString {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        // str = str.replace(s1, s2);
        // System.out.println(str);

        
            String result = "";
            int i = 0;

            while (i < str.length()) {

                if (i + s1.length() <= str.length() &&
                    str.substring(i, i + s1.length()).equals(s1)) {

                    result = result + s2;
                    i = i + s1.length();
                } else {
                    result = result + str.charAt(i);
                    i++;
                }
            }

            System.out.println(result);

    }
}

    
