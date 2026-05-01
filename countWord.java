/*21. WAP in C to count words in given string using goto.
 i/p:char s[20]=”hi 5 #$2 cs”;
 o/p: word count= 4

 */
import java.util.*;
public class countWord {
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        char []ch = str.toCharArray();

        int count=0;
        for (int i =0; i<ch.length; i++){
            if(ch[i]>= 'a' && ch[i]<= 'z'||ch[i]>= 'A' && ch[i]<= 'Z'){
                count++;

            }
        }
        System.out.println(count);

    }
    
}
