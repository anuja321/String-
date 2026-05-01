/*7.WAP in C to count set bit all char in string.
 i/p: char s[10]=”bcd”;
 o/p: 3 4 3
 */

import java.util.Scanner;

public class countSetBinary {

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        char [] ch = str.toCharArray();
        int count =0;

       for (int i = 0; i < ch.length; i++) {
            int ascii = (int) ch[i];
            String binary = String.format("%8s", Integer.toBinaryString(ascii)).replace(' ', '0'); // pad to 8 bits

            System.out.printf("%c --> %s%n", ch[i], binary);

           for (int j = 0; j < binary.length(); j++) {
            if (binary.charAt(j) == '1') {
                count++;
            }

        }

    }
    System.out.println("Total set bits = " + count);

}
}

