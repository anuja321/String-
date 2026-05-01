/*3.WAP in C to count digits in string using pointer .
 i/p: char s[20]=”p6c3s1 123 ok7”;
 o/p: count = 7
 */

import java.util.Scanner;

public class countDigit {
     public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine(); 
        char[] ch = str.toCharArray();
        int count =0;
        for (int i =0;i<ch.length; i++){
            if(ch[i] >='0' && ch[i] <= '9'){
                count ++;
            }
        }
        System.out.println(count);

    
    
}
}