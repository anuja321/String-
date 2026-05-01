/*4.WAP in C to print ascii , octal , hex of given string.
 i/p : char s[10]=”program” ;
 o/p : p --> 112 160 70
 r ---> 
 */

import java.util.Scanner;
public class printAsciiOctal {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();

        for (char c : str.toCharArray()) {
            System.out.printf("%c --> %d %o %X%n", c, (int)c, (int)c, (int)c);

            /*
        char[] ch = str.toCharArray();
        for (char c : ch) {
            int ascii = (int) c;                     // ASCII value
            String octal = Integer.toOctalString(ascii);  // Octal
            String hex = Integer.toHexString(ascii);      // Hex

            System.out.println(c + " --> " + ascii + " " + octal + " " + hex);
        }
    }
}

             */
        }
    }
}


