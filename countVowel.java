/*29.WAP in C to count vowels in string using do-while .
 i/p: s[20]=”abc pqr aeio”
 o/p: vowels count= 5 */

import java.util.*;

public class countVowel {
    public static void main (String []args){
        Scanner sc  = new Scanner (System.in);
        String str = sc.nextLine();
        int count = 0;
/* 
        for (int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch== 'a' || ch=='e' ||ch=='i'|| ch=='o' ||ch=='u'){

                count++;
            }
        }
        System.out.println(count);

        */
       int i =0;
            while(i<str.length()){
                char ch = str.charAt(i);
                 if(ch== 'a' || ch=='e' ||ch=='i'|| ch=='o' ||ch=='u'){

                count++;
            }
            i++;
        }
        System.out.println(count);

            }

    }
    

