/*36. WAP in C to merge 2 string to another string.
i/p: s1[10]=”1234” s2[10]=”ABCD”
o/p : s3[20]=”1A2B3C4D”

37. WAP in C to merge 2 string to another string.
i/p: s1[10]=”12” s2[10]=”ABCD”
o/p : s3[20]=”1A2BCD”
*/
import java.util.*;
public class mergeTwoString {
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
         String str = sc.nextLine();
         String st = sc.nextLine();

         char []a = str.toCharArray();
         char []b = st.toCharArray();

        
         char []result  = new char[a.length+b.length];
         int idx =0;
         int i =0,j =0;

         while(i<a.length && j< b.length){
            result[idx++]= a[i++];
            result[idx++]= b[j++];
         }

         //for remaining 

          while(i<a.length){
            result[idx++]= a[i++];
            
         }

          while( j< b.length){
            result[idx++]= b[j++];
         }


         System.out.println(new String (result));



    }
    
}
