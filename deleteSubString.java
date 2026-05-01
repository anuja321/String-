/*46. WAP in C delete substring from main string .
 i/p: char m[20]=”abc45 vector”,s[10]=”abc”;
 o/p: char m[20]=”45 vector”;


 47. WAP in C delete substring from main string .
 i/p: char m[20]=”abc45 78abc”,s[10]=”abc”;
 o/p: char m[20]=”45 78”;

 */
import java.util.*;
public class deleteSubString {
    public static void main (String []args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s1 = sc.nextLine();
        char[] ch = s1.toCharArray();

        System.out.println("Enter the string:");
        String s2 = sc.nextLine();
        char[] ch1 = s2.toCharArray();

        String result  = Substring(ch,ch1);
        System.out.println(result);

    }
        public static String Substring(char []ch,char[]ch1 ){

            String result = "";
            for(int i =0; i<ch.length;i++){
            int j =0;
            while (j < ch1.length && i + j < ch.length && ch[i + j] == ch1[j]) {
                j++;
               
            }
            if (j == ch1.length) {
                i = i + ch1.length-1;
        }
        // else copy character
        else {
            result = result + ch[i];
           
        }
            }
            return result;
        } 
        
}



   
