import java.util.*;
public class nonRepeatingFirstChar {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        String  str = sc.nextLine();
        System.out.println(nonRepeating (str));
      
       
    }
    public static char nonRepeating (String str){
         int n = str.length();
        char [ ] c = str.toCharArray();

        for (int i =0 ; i<n; i++){
          //  char ch = str.charAt(i);
            for (int j =i+1; j<n; j++){
                if(c[i]==c[j]){
                    return c [j];
                }
                else {
                    return c[i];
                }
                
            }
        }
        return ;
    }





    

    
}
