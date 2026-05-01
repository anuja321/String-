/*32.WAP in C to remove conjucutive spaces in string.
 i/p: s[20]=”abc   coding    sirji”
 o/p: abc coding sirji
 */

import java.util.*;
public class removeConjucutiveSpace {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        char []ch = str.toCharArray();
        String result = "";

        for(int i =0; i<ch.length; i++){
            if(ch[i]!=' '){
                result = result+ch[i];

            }else{
                 if(i > 0 && ch[i - 1] != ' '){
                    result = result + ch[i];
                }
            }
        }

        System.out.println(result);


       

    }

}
    

