/*14.WAP in C to delete 0th index char from string.
 i/p: char s[20]=”coding sirji”;
 o/p: oding sirji 
 */


import java.util.*;

public class deleteZeroIndex{
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();

        String s ="";

        for (int i =1; i<str.length();i++){
                s = s+str.charAt(i);
        }
        System.out.println(s);
    }
}