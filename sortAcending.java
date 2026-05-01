/*30. WAP in C to sort the string in ascending order
using while loop only .
 i/p: char s[10]= ”Aa1Bb2Cc3”;
 o/p: 123ABCabc

 */
import java.util.*;
public class sortAcending {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        char [] ch = str.toCharArray();

        for (int i =0; i< str.length(); i++){
            for (int j =i+1; j<str.length(); j++){
                if(ch[i]>ch[j]){
                    char temp = ch[i];
                    ch[i] = ch[j];
                    ch[j] = temp;
                }

            }
        }
        System.out.println(new String (ch));
    }

    
}
