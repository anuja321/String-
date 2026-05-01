/*15.WAP in C to delete first 3 char from string.
 i/p: char s[10]=”armstrong num”
 o/p: strong num
 */


import java.util.Scanner;

public class deleteFirstThreeIndex {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine();
        
        String s ="";

        for (int i =3; i<str.length();i++){
                s = s+str.charAt(i);
        }
        System.out.println(s);
    }
}
    

