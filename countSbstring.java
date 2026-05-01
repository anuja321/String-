/*45. WAP in C to count substring in main string .
 i/p: char m[20]=”abcd cd 12cd”, s[5]=”cd”
 o/p: count = 3 time
 */
import java.util.*;
public class countSbstring {

        public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s1 = sc.nextLine();
        char[] ch = s1.toCharArray();

        System.out.println("Enter the string:");
        String s2 = sc.nextLine();
        char[] ch1 = s2.toCharArray();

        int result  = Substring(ch,ch1);
        System.out.println(result);

    }
        public static int Substring(char []ch,char[]ch1 ){
            int count = 0;
           

            for(int i =0; i<ch.length-ch1.length;i++){
                int j =0;
            while (j < ch1.length && ch[i + j] == ch1[j]) {
                j++;
            }
            if (j == ch1.length) {
                count ++;
            }
            
            }
        return count;
        }
}


    


    

