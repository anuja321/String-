/*26. WAP in C to print word ending with letter ‘g’.
 i/p: char s[20]=”c ds coding doing”;
 o/p: coding doing
 */

import java.util.*;
public class endWithSpecificLetter {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char k = sc.next().charAt(0);

        String []word = str.split(" ");
        String s ="";
       
        
        for(int i =0; i<word.length;i++){
            char [] ch = word[i].toCharArray();
        
                if(ch[ch.length-1]== k){
                s = s+word[i]+" ";
            }
            
        }
        System.out.println(s);
    }
    
}
