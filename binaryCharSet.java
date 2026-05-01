/*6.WAP in C to print binary of all char in string .
 i/p: char s[20]=”12 ab AB”;
 o/p:

 */
import java.util.*;
public class binaryCharSet {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        char [] ch = str.toCharArray();


       for (int i = 0; i < ch.length; i++) {
            int ascii = (int) ch[i];
            String binary = String.format("%8s", Integer.toBinaryString(ascii)).replace(' ', '0'); // pad to 8 bits
            System.out.printf("%c --> %s%n", ch[i], binary);
        }

        }

    }
    

