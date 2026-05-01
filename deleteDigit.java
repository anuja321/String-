/*16. WAP in c to delete digits from string .
 i/p: char s[20]=”covid19 a12b”;
 o/p: covid ab

 */

import java.util.Scanner;

public class deleteDigit {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();
        
        String s ="";
        char []ch = str.toCharArray();

        for (int i =0; i<str.length();i++){
            if(ch[i]>= '0'&&ch[i]<='9'){
                continue;
            }
            s = s+str.charAt(i);
        }
        System.out.println(s);
    }
}
    

/* String s = "";

for (int i = 0; i < ch.length; i++) {
    if (ch[i] < '0' || ch[i] > '9') {
        s = s + ch[i];
    }
}
*/

/*StringBuilder s = new StringBuilder();
for (int i = 0; i < ch.length; i++) {
    if (ch[i] < '0' || ch[i] > '9') {
        s.append(ch[i]);
    }
}
System.out.println(s.toString());
*/