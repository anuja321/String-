/*
18. WAP in C to insert a char at 2nd index in string .
 i/p: char s[10]=”abcdef” , in=2 , ch=’9’;
 o/p: ab9cdef */

import java.util.Scanner;

public class insertSecondIndex {
     public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();

        System.out.println("Enter the char index : ");
        int  idx = sc.nextInt();

        System.out.println("Enter the element for the insert : ");
        char chh = sc.next().charAt(0);
        
        String s ="";

        for (int i =0; i<str.length(); i++){
            if(i==idx){
                s = s+chh;
            }
            s = s+ str.charAt(i);
            }
            System.out.println(s);

        }
    
    }

/*// if index is at the end
        if (index == str.length()) {
            result = result + ch;
        }
*/