import java.util.*;
public class palindrome {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        System.out.println(ispalindrome(str));
    }
       
        public static boolean ispalindrome(String str){
            int i = 0, j = str.length()-1;
           while(i<=j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }else {
                i++;
                j--;
            }
 
        }
        return true;
    }

    /*   
     //this is not good method;
      public static boolean palimdrome(String str,char[]ch){
        int j = str.length()-1;
        int i =0;
        while(i<j){
            char t = ch[i];
            ch[i]= ch[j];
            ch[j] = t;
            i++;
            j--;
            }
            String s = new String(ch);
            if(s.equals( str)){
                return true;
            }
        return false;
            
        }
*/
       
      
    

}