/*5. WAP in C to add digits in string using char pointer.
 i/p: char s[20]= “123 hello by6” , *cp;
 o/p:  */

import java.util.Scanner;

public class addDidgit {
     public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine(); 
        char[] ch = str.toCharArray();
        int sum =0;

        for(int i = 0; i<ch.length;i++){
            if(ch[i]>= '0' && ch[i]<='9'){
                sum = sum +(ch[i]-'0');
            }

        }
        System.out.println(sum);

    
}
}