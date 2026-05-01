/*
27.WAP in C to reverse 1st word in string using pointer.
 i/p: char s[20]=”vector india pvt”;
 o/p: rotcev india pvt */


import java.util.*;
public class reverseFirstWord {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        char []ch = str.toCharArray();

        int i = 0;
        int j = 0;

        // find end of first word
        while (j < ch.length && ch[j] != ' ') {
            j++;
        }
       j =j-1;// j--; 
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

    
    


