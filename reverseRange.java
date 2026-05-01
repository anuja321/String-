/*43.WAP in C to reverse word lenght > 4 in string.
 i/p: char s[20]=“ias abcde mkdir ”;
 o/p:char s[20= “ias edcba irdkm ”; 
 */
import java.util.*;
public class reverseRange{
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    String str = sc.nextLine();


    String [] word = str.split(" ");

    for (int i =0; i<word.length; i++){
     char[] arr = word[i].toCharArray();
     if(arr.length> 4){
         int j = 0;
            int k = arr.length - 1;


            while (j < k) {
                char temp = arr[j];
                arr[j] = arr[k];
                arr[k] = temp;
                j++;
                k--;
            }

     }
            System.out.print(new String(arr)+" ");
        }     
}
}