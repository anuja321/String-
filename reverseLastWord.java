/*
28. WAP in C to reverse last word in string .
 i/p: char s[30]=”vector india coding 123”;
 o/p: vecor india coding 321
 */


import java.util.*;
public class reverseLastWord {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        char []ch = str.toCharArray();

        int i = 0;
        int j = ch.length-1;

        // find end of last word
        
        while (j >= ch.length && ch[j] == ' ') {
            j--;
        }
       j = j-1; // j--; 
        // reverse first word only
        while (i < j) {
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }

        System.out.println(new String(ch));
    
    }
}

    
    


