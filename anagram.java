/*41.WAP in C to check 2 strings are anagram or not.
 i/p: char s1[10]=”2h#p”, s2[10]=”&p2h”;
 o/p: Yes both string Ana
 */


import java.util.*;
public class anagram {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        boolean result = anagram(s1,s1);
        System.out.println(result);

    }
        public static boolean anagram(String s1 ,String s2){
            if(s1.length() != s2.length()){
            return false;
            }
            char []arr1 = s1.toCharArray();
            char []arr2 = s2.toCharArray();
          
            Arrays.sort(arr1);
            Arrays.sort(arr2);

            for (int i =0; i<arr1.length; i++){
                if(arr1[i] != arr2[i] ){
                return false;
            }
        }
            return true;
            }

        }
    
    

