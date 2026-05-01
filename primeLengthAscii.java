/*8.WAP in C to check string lenght is prime or not.
 i/p: char s[10]= ”pawan”;
 o/p: yes 5 is prime number 
 */

import java.util.*;
public class primeLengthAscii {

    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        char [] ch = str.toCharArray();
        
        for(int i =0; i<ch.length; i++){
            int n = ch[i];
            int count =0;
            System.out.println(n);

            for(int j =1; j<=n ; j++){
                if(n%j==0){
                    count ++;
                }
                
            }if(count ==2){
                System.out.println("yes "+ n+" is a prime number");
            }else{
                System.out.println("no "+ n+" is a not prime number");
            }
        }
    }
    
}
